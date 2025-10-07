import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.softech.jobapplications.dataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

object DataStoreManager {
    private val LIST_KEY = stringPreferencesKey("int_list") // Key for the list
    private val gson = Gson()

    // Save a list of Integers
    suspend fun saveIntList(context: Context, intList: List<Int>) {
        val jsonString = gson.toJson(intList) // Convert list to JSON string
        context.dataStore.edit { preferences ->
            preferences[LIST_KEY] = jsonString
        }
    }

    // Retrieve the list of Integers
    fun getIntList(context: Context): Flow<List<Int>> {
        return context.dataStore.data.map { preferences ->
            val jsonString = preferences[LIST_KEY] ?: "[]"
            val type = object : TypeToken<List<Int>>() {}.type
            gson.fromJson(jsonString, type) ?: emptyList()
        }
    }
}
