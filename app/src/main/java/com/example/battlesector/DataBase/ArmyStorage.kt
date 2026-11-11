package com.example.battlesector.database

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

object ArmyStorage {
    private const val PREFS = "battle_sector_data"
    private const val KEY_ARMIES = "armies_v1"
    private const val SLOT_COUNT = 3

    fun loadAll(context: Context): List<ArmyList?> {
        val json = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_ARMIES, null) ?: return List(SLOT_COUNT) { null }

        return try {
            val array = JSONArray(json)
            List(SLOT_COUNT) { index ->
                if (index >= array.length() || array.isNull(index)) null
                else decodeArmy(array.getJSONObject(index))
            }
        } catch (_: Exception) {
            List(SLOT_COUNT) { null }
        }
    }

    fun save(context: Context, slot: Int, army: ArmyList?) {
        if (slot !in 0 until SLOT_COUNT) return
        val current = loadAll(context).toMutableList()
        current[slot] = army
        val array = JSONArray()
        current.forEach { item ->
            array.put(if (item == null) JSONObject.NULL else encodeArmy(item))
        }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_ARMIES, array.toString())
            .apply()
    }

    private fun encodeArmy(army: ArmyList) = JSONObject().apply {
        put("name", army.name)
        put("faction", army.faction.name)
        put("pointLimit", army.pointLimit)
        val unitsArray = JSONArray()
        army.units.forEach { unit ->
            unitsArray.put(JSONObject().apply {
                put("name", unit.name)
                put("category", unit.category.name)
                put("points", unit.points)
                put("count", unit.count)
            })
        }
        put("units", unitsArray)
    }

    private fun decodeArmy(json: JSONObject): ArmyList {
        val faction = runCatching {
            Faction.valueOf(json.optString("faction", Faction.SPACE_MARINES.name))
        }.getOrDefault(Faction.SPACE_MARINES)

        val unitsJson = json.optJSONArray("units") ?: JSONArray()
        val units = buildList {
            for (i in 0 until unitsJson.length()) {
                val item = unitsJson.optJSONObject(i) ?: continue
                val category = runCatching {
                    UnitCategory.valueOf(item.optString("category"))
                }.getOrNull() ?: continue
                add(
                    SelectedUnit(
                        name = item.optString("name", "Unknown unit"),
                        category = category,
                        points = item.optInt("points", 0),
                        count = item.optInt("count", 1).coerceAtLeast(1)
                    )
                )
            }
        }

        return ArmyList(
            name = json.optString("name", "Army list name"),
            faction = faction,
            pointLimit = json.optInt("pointLimit", 2000),
            units = units
        )
    }
}
