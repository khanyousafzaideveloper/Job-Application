package com.softech.jobapplications

import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.os.SystemClock
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.google.accompanist.systemuicontroller.rememberSystemUiController
import com.softech.imei_27jan25.Drawer
import com.softech.jobapplications.ui.theme.JobApplicationsTheme
import com.softech.jobs_ui.App
import com.softech.jobs_ui.NotificationReceiver
import com.softech.jobs_ui.Screens
import com.softech.jobs_ui.data.jobList
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter", "UnrememberedMutableState",
        "ContextCastToActivity"
    )
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        val index: MutableState<Int> =  mutableStateOf((0..<jobList.size).random())
        scheduleNotification(this, index)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val drawerState = rememberDrawerState(DrawerValue.Closed)
            val configuration = LocalConfiguration.current
            val scope = rememberCoroutineScope()
            val screenWidthDp = configuration.screenWidthDp.dp * 0.85f
            val progress = remember { Animatable(0f) }
            val refresh =  remember { mutableStateOf(false) }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 1001)
            }


            LaunchedEffect(refresh.value) {
                if(refresh.value) {
                    progress.animateTo(
                        targetValue = 1f,
                        animationSpec = tween(durationMillis = 2000) // 1 second
                    )
                    progress.snapTo(0f)
                    refresh.value = false
                }
            }

            JobApplicationsTheme {
                ModalNavigationDrawer(
                    drawerContent = {
                        Drawer(modifier = Modifier.width(screenWidthDp))
                    },
                    drawerState = drawerState
                ) {
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        topBar = {
                            if (navBackStackEntry?.destination?.route == Screens.Home.name) {
                                TopAppBar(
                                    navigationIcon = {
                                        if (navBackStackEntry?.destination?.route != Screens.Home.name) {
                                            IconButton(onClick = { navController.navigateUp() }) {
                                                Icon(
                                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                                                    contentDescription = null,
                                                    modifier = Modifier.size(30.dp),
                                                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                                                )
                                            }
                                        } else {
                                            IconButton(onClick = {
                                                scope.launch { drawerState.open() }
                                            }) {
                                                Icon(
                                                    Icons.Default.Menu,
                                                    contentDescription = "Menu",
                                                    tint = MaterialTheme.colorScheme.onPrimaryContainer
                                                )
                                            }
                                        }
                                    },
                                    title = {
                                        Text(
                                            "Home",
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    },
                                    actions = {
                                        IconButton(onClick = { navController.navigate(Screens.Notification.name) }) {
                                            Icon(
                                                Icons.Default.Notifications,
                                                contentDescription = "Notifications",
                                                tint = MaterialTheme.colorScheme.onPrimaryContainer
                                            )
                                        }
                                        IconButton(onClick = { refresh.value = true }) {
                                            Icon(
                                                Icons.Default.Refresh,
                                                contentDescription = "Refresh",
                                                tint = MaterialTheme.colorScheme.onPrimaryContainer
                                            )
                                        }
                                        IconButton(onClick = { navController.navigate(Screens.Favorite.name)}) {
                                            Icon(
                                                Icons.Default.Favorite,
                                                modifier = Modifier,
                                                contentDescription = "favorites",
                                                tint = MaterialTheme.colorScheme.onPrimaryContainer
                                            )
                                        }
                                    },
                                    colors = TopAppBarDefaults.topAppBarColors(
                                        containerColor = MaterialTheme.colorScheme.primaryContainer
                                    )
                                )
                            }
                        },
                    ) { innerPadding ->
                        val activity = LocalContext.current as? Activity

                        LaunchedEffect(Unit) {
                            activity?.let {
                                val window = activity.window
                                window.statusBarColor = Color(0xFF005AB5).toArgb()
                                WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars =
                                    false
                            }
                        }

                        val systemUiController = rememberSystemUiController()

                        LaunchedEffect(Unit) {
                            systemUiController.setNavigationBarColor(
                                color = Color(0xFF005AB5),
                                darkIcons = false
                            )
                        }
                        if (refresh.value) {
                            Column(
                                modifier = Modifier
                                    .padding(innerPadding)
                                    .fillMaxSize(),
                                verticalArrangement = Arrangement.Center,
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                LinearProgressIndicator(
                                    progress = { progress.value },
                                    modifier = Modifier
                                        .fillMaxWidth(0.8f)
                                        .padding(12.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer
                                )
                            }
                        } else {
                            App(modifier = Modifier.padding(innerPadding), navController)
                        }
                    }
                }
            }
        }
    }
}
//Photo by <a href="https://unsplash.com/@nahelabdlhadi?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Nahel Abdul Hadi</a> on <a href="https://unsplash.com/photos/person-wearing-mask-flha0KwRrRc?utm_content=creditCopyText&utm_medium=referral&utm_source=unsplash">Unsplash</a>

val Context.dataStore by preferencesDataStore(name = "settings")
@SuppressLint("MissingPermission")
fun scheduleNotification(context: Context, index: MutableState<Int>) {
    val title = jobList[index.value].title
    val description = jobList[index.value].courseDescriptions.random()
    runBlocking {
        saveNotificationData(context, index.value)
    }
    val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    val intent = Intent(context, NotificationReceiver::class.java).apply {
        putExtra("NOTIFICATION_TITLE", title)
        putExtra("NOTIFICATION_CONTENT", description)
    }

    val pendingIntent = PendingIntent.getBroadcast(
        context,
        0,
        intent,
        PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
    )

    val triggerTime = SystemClock.elapsedRealtime() + 1 * 60 * 100 // 1 hour from now

    // For exact alarm (API 23+)
    alarmManager.setExactAndAllowWhileIdle(AlarmManager.ELAPSED_REALTIME_WAKEUP, triggerTime, pendingIntent)
}


suspend fun saveNotificationData(context: Context, jobIndex: Int) {
    val dataStore = context.dataStore
    val index = stringPreferencesKey("index")

    dataStore.edit { preferences ->
        preferences[index] = jobIndex.toString()
    }
}



fun getNotificationDataFlow(dataStore: DataStore<Preferences>): Flow<String?> {
    val titleKey = stringPreferencesKey("index")

    return dataStore.data.map { preferences ->
        val title = preferences[titleKey]
        if (title != null) {
            title
        } else {
            ""
        }
    }
}