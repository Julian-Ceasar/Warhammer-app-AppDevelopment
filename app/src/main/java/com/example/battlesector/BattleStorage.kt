package com.example.battlesector

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import com.example.battlesector.database.Faction

object BattleStorage {
    private const val PREFS = "battle_sector_data"
    private const val KEY_BATTLES = "battles_v1"

    fun load(context: Context): List<Battle> {
        val raw = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(KEY_BATTLES, null) ?: return List(3) { Battle() }

        return try {
            val array = JSONArray(raw)
            List(maxOf(3, array.length())) { index ->
                if (index >= array.length() || array.isNull(index)) Battle()
                else {
                    val item = array.getJSONObject(index)
                    Battle(
                        left = item.optInt("left", 0),
                        right = item.optInt("right", 0),
                        leftFaction = parseFaction(item.optString("leftFaction")),
                        rightFaction = parseFaction(item.optString("rightFaction"))
                    )
                }
            }
        } catch (_: Exception) {
            List(3) { Battle() }
        }
    }

    fun save(context: Context, battles: List<Battle>) {
        val array = JSONArray()
        battles.forEach { battle ->
            array.put(JSONObject().apply {
                put("left", battle.left)
                put("right", battle.right)
                put("leftFaction", battle.leftFaction?.name ?: JSONObject.NULL)
                put("rightFaction", battle.rightFaction?.name ?: JSONObject.NULL)
            })
        }
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_BATTLES, array.toString())
            .apply()
    }

    private fun parseFaction(value: String): Faction? =
        runCatching { Faction.valueOf(value) }.getOrNull()
}
