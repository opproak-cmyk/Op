package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AreaUnit
import com.example.model.ChecklistPhase
import com.example.model.ChecklistTask
import com.example.model.FinishTier
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.gharDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "ghar_nirman_prefs"
)

data class SavedUserState(
    val completedTaskIds: Set<String> = emptySet(),
    val bookmarkedIds: Set<String> = emptySet(),
    val customTasks: List<ChecklistTask> = emptyList(),
    val calcAreaValue: Float = 1000f,
    val calcAreaUnit: AreaUnit = AreaUnit.SQ_FT,
    val calcFloors: Float = 2.5f,
    val calcFinishTier: FinishTier = FinishTier.STANDARD
)

class ProgressPreferences(private val context: Context) {

    private object Keys {
        val COMPLETED_TASKS = stringSetPreferencesKey("completed_task_ids")
        val BOOKMARKS = stringSetPreferencesKey("bookmarked_ids")
        val CUSTOM_TASKS_JSON = stringPreferencesKey("custom_tasks_json")
        val CALC_AREA = floatPreferencesKey("calc_area_value")
        val CALC_UNIT = stringPreferencesKey("calc_area_unit")
        val CALC_FLOORS = floatPreferencesKey("calc_floors")
        val CALC_TIER = stringPreferencesKey("calc_finish_tier")
    }

    val stateFlow: Flow<SavedUserState> = context.gharDataStore.data.map { prefs ->
        val unit = runCatching {
            AreaUnit.valueOf(prefs[Keys.CALC_UNIT] ?: AreaUnit.SQ_FT.name)
        }.getOrDefault(AreaUnit.SQ_FT)
        val tier = runCatching {
            FinishTier.valueOf(prefs[Keys.CALC_TIER] ?: FinishTier.STANDARD.name)
        }.getOrDefault(FinishTier.STANDARD)

        SavedUserState(
            completedTaskIds = prefs[Keys.COMPLETED_TASKS] ?: emptySet(),
            bookmarkedIds = prefs[Keys.BOOKMARKS] ?: emptySet(),
            customTasks = decodeCustomTasks(prefs[Keys.CUSTOM_TASKS_JSON]),
            calcAreaValue = prefs[Keys.CALC_AREA] ?: 1000f,
            calcAreaUnit = unit,
            calcFloors = prefs[Keys.CALC_FLOORS] ?: 2.5f,
            calcFinishTier = tier
        )
    }

    suspend fun toggleTask(taskId: String) {
        context.gharDataStore.edit { prefs ->
            val current = (prefs[Keys.COMPLETED_TASKS] ?: emptySet()).toMutableSet()
            if (!current.add(taskId)) {
                current.remove(taskId)
            }
            prefs[Keys.COMPLETED_TASKS] = current
        }
    }

    suspend fun resetCompletedTasks() {
        context.gharDataStore.edit { prefs ->
            prefs[Keys.COMPLETED_TASKS] = emptySet()
        }
    }

    suspend fun toggleBookmark(itemId: String) {
        context.gharDataStore.edit { prefs ->
            val current = (prefs[Keys.BOOKMARKS] ?: emptySet()).toMutableSet()
            if (!current.add(itemId)) {
                current.remove(itemId)
            }
            prefs[Keys.BOOKMARKS] = current
        }
    }

    suspend fun addCustomTask(title: String, detail: String) {
        context.gharDataStore.edit { prefs ->
            val list = decodeCustomTasks(prefs[Keys.CUSTOM_TASKS_JSON]).toMutableList()
            val newId = "custom_${System.currentTimeMillis()}"
            list.add(
                ChecklistTask(
                    id = newId,
                    title = title.trim(),
                    detail = detail.trim(),
                    phase = ChecklistPhase.CUSTOM,
                    isCustom = true
                )
            )
            prefs[Keys.CUSTOM_TASKS_JSON] = encodeCustomTasks(list)
        }
    }

    suspend fun deleteCustomTask(taskId: String) {
        context.gharDataStore.edit { prefs ->
            val list = decodeCustomTasks(prefs[Keys.CUSTOM_TASKS_JSON]).filterNot { it.id == taskId }
            prefs[Keys.CUSTOM_TASKS_JSON] = encodeCustomTasks(list)
            val completed = (prefs[Keys.COMPLETED_TASKS] ?: emptySet()).toMutableSet()
            completed.remove(taskId)
            prefs[Keys.COMPLETED_TASKS] = completed
        }
    }

    suspend fun saveCalculatorState(
        areaValue: Float,
        areaUnit: AreaUnit,
        floors: Float,
        finishTier: FinishTier
    ) {
        context.gharDataStore.edit { prefs ->
            prefs[Keys.CALC_AREA] = areaValue
            prefs[Keys.CALC_UNIT] = areaUnit.name
            prefs[Keys.CALC_FLOORS] = floors
            prefs[Keys.CALC_TIER] = finishTier.name
        }
    }

    private fun decodeCustomTasks(rawJson: String?): List<ChecklistTask> {
        if (rawJson.isNullOrBlank()) return emptyList()
        return runCatching {
            val array = JSONArray(rawJson)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    add(
                        ChecklistTask(
                            id = obj.getString("id"),
                            title = obj.getString("title"),
                            detail = obj.optString("detail", ""),
                            phase = ChecklistPhase.CUSTOM,
                            isCustom = true
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    private fun encodeCustomTasks(tasks: List<ChecklistTask>): String {
        val array = JSONArray()
        tasks.forEach { task ->
            val obj = JSONObject()
            obj.put("id", task.id)
            obj.put("title", task.title)
            obj.put("detail", task.detail)
            array.put(obj)
        }
        return array.toString()
    }
}
