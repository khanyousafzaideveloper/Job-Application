package com.softech.jobs_ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update

class JobsViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(AppBarState())
    val uiState: StateFlow<AppBarState> = _uiState


    data class AppBarState(
        val showTopAppBar: Boolean = false,
        val showBottomAppBar: Boolean = false,
        val title: String = ""
    )

    fun updateAppBarState(route: String?) {
        _uiState.update {
            it.copy(
                showTopAppBar = TopAppBarVisibility.entries.any { top -> top.route == route },
                showBottomAppBar = !BottomAppBarVisibility.entries
                    .any { bottom -> bottom.route == route },
                title = getTitleForRoute(route)
            )
        }
    }

    private enum class BottomAppBarVisibility(val route: String) {
//        SPLASH_SCREEN(Screens.Start.name),
//        SETTINGS(Screens.Settings.name),
//        FORM(Screens.Form.name),
//        SUBMIT(Screens.SubmitScreen.name),
//        SECRET_CODES(Screens.IMEIInfo.name),
//        SITE(Screens.CheckIMEI.name),
//        CODES("brand/{data}");
    }

    private fun getTitleForRoute(route: String?): String {
        return when (route) {
            Screens.Home.name -> "Home Screen"
//            Screens.DeviceDetail.name ->"Device Information"
//            Screens.CountryCodes.name->"Country Codes"
//            Screens.IMEIInfo.name -> "IMEI Information"
//            Screens.CheckIMEI.name -> "IMEI Techniques"
//            Screens.Form.name -> "Unlock Form"
//            "brand/{data}" -> "Secrets Codes"
            else -> ""
        }
    }

    private enum class TopAppBarVisibility(val route: String) {
        REQUEST_TO_UNLOCK(Screens.Home.name),
//        COUNTRY_CODES(Screens.CountryCodes.name),
//        DEVICE_INFO(Screens.DeviceDetail.name),
//        BRAND_SELECTOR(Screens.IMEIInfo.name),
//        UNLOCK_FORM(Screens.Form.name),
//        CHECK_IMEI(Screens.CheckIMEI.name),
//        BRAND_DATA("brand/{data}");
    }

    fun shareApp(context: Context) {
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(
                Intent.EXTRA_TEXT,
                "Hey check out my app at: https://play.google.com/store/apps/details?id=com.faappsmania.checkimiedevice"
            )
        }
        context.startActivity(intent)
    }

    fun moreApps(context: Context) {
        val intent = Intent(Intent.ACTION_VIEW)
        intent.data =
            Uri.parse("https://play.google.com/store/apps/developer?id=FA+Apps+Mania&hl=en")
        context.startActivity(intent)
    }

    suspend fun addIntToList(context: Context, newInt: Int) {
        val currentList = DataStoreManager.getIntList(context).first() // Get existing list
        val updatedList = currentList + newInt // Append new integer
        DataStoreManager.saveIntList(context, updatedList) // Save updated list
    }

}