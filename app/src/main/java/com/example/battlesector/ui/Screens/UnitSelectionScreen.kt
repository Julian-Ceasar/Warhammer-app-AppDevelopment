package com.example.battlesector.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.battlesector.Header
import com.example.battlesector.database.ArmyList
import com.example.battlesector.database.Faction
import com.example.battlesector.database.SelectedUnit
import com.example.battlesector.database.UnitCategory
import com.example.battlesector.database.UnitOption
import com.example.battlesector.ui.components.AppBlack
import com.example.battlesector.ui.components.AppRed
import com.example.battlesector.ui.components.AppWhite

@Composable
fun UnitSelectionScreen(
    faction: Faction,
    category: UnitCategory,
    army: ArmyList,
    onBack: () -> Unit,
    onUnitClick: (UnitOption, Int) -> Unit
) {
    // Show the whole roster grouped by category, like the reference screenshots.
    val categories = UnitCategory.entries
    var expandedCategories by remember(faction) {
        mutableStateOf(setOf(category))
    }
    val allUnits = remember(faction) {
        categories.flatMap { getUnitsFor(faction, it) }
    }

    Column(Modifier.fillMaxSize()) {
        Header(title = "Army Roster", onBack = onBack)

        Column(
            Modifier.padding(horizontal = 8.dp),
            verticalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Text(
                text = army.name,
                modifier = Modifier.padding(horizontal = 7.dp),
                color = AppWhite,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "${faction.displayName} • ${army.totalPoints} / ${army.pointLimit} pts",
                modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp),
                color = AppRed,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )

            categories.forEach { group ->
                val groupUnits = allUnits.filter { it.category == group }
                val chosenInGroup = army.units.filter { it.category == group }
                val isExpanded = group in expandedCategories

                Row(
                    Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .clip(RoundedCornerShape(7.dp))
                        .background(Color(0xFF29292D))
                        .clickable {
                            expandedCategories = if (isExpanded) {
                                expandedCategories - group
                            } else {
                                expandedCategories + group
                            }
                        }
                        .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        group.displayName,
                        modifier = Modifier.weight(1f),
                        color = AppWhite,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "${chosenInGroup.sumOf { it.count }} selected  ${if (isExpanded) "▾" else "▸"}",
                        color = Color.LightGray,
                        fontSize = 11.sp
                    )
                }

                if (isExpanded) {
                    // Selected units appear directly underneath their category.
                    chosenInGroup.forEach { selected ->
                        val option = groupUnits.firstOrNull { it.name == selected.name }
                            ?: UnitOption(selected.name, selected.category, selected.points)
                        SelectedUnitRow(
                            selected = selected,
                            onMinus = { onUnitClick(option, -1) },
                            onPlus = { onUnitClick(option, 1) }
                        )
                    }

                    // Unselected units are listed below the selected roster entries.
                    groupUnits.filter { option ->
                        chosenInGroup.none { it.name == option.name }
                    }.forEach { option ->
                        AvailableUnitRow(
                            option = option,
                            onAdd = { onUnitClick(option, 1) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SelectedUnitRow(
    selected: SelectedUnit,
    onMinus: () -> Unit,
    onPlus: () -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(6.dp))
            .background(Color(0xFF3A3A3E))
            .padding(horizontal = 9.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(
                selected.name,
                color = AppWhite,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                "${selected.points} pts each • ${selected.points * selected.count} pts total",
                color = Color.LightGray,
                fontSize = 11.sp
            )
        }
        Text(
            "−",
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .clickable(onClick = onMinus)
                .padding(horizontal = 12.dp, vertical = 4.dp),
            color = AppWhite,
            fontSize = 23.sp
        )
        Text(
            selected.count.toString(),
            color = AppWhite,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp
        )
        Text(
            "+",
            modifier = Modifier
                .clip(RoundedCornerShape(6.dp))
                .clickable(onClick = onPlus)
                .padding(horizontal = 12.dp, vertical = 4.dp),
            color = AppRed,
            fontSize = 23.sp
        )
    }
}

@Composable
private fun AvailableUnitRow(
    option: UnitOption,
    onAdd: () -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .height(43.dp)
            .clip(RoundedCornerShape(5.dp))
            .background(Color(0xFF202023))
            .padding(start = 9.dp, end = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            option.name,
            modifier = Modifier.weight(1f),
            color = AppWhite,
            fontSize = 13.sp
        )
        Text(
            "${option.points} pts",
            color = Color(0xFF9CBDEB),
            fontSize = 12.sp
        )
        Text(
            "+",
            modifier = Modifier
                .clickable(onClick = onAdd)
                .padding(horizontal = 13.dp, vertical = 4.dp),
            color = AppWhite,
            fontSize = 24.sp
        )
    }
}

private fun getUnitsFor(faction: Faction, category: UnitCategory): List<UnitOption> {
    return when (faction) {
        Faction.SPACE_MARINES -> when (category) {
            UnitCategory.EPIC_HERO -> listOf(
                UnitOption("Marneus Calgar", category, 185),
                UnitOption("Roboute Guilliman", category, 285)
            )
            UnitCategory.CHARACTER -> listOf(
                UnitOption("Captain", category, 80),
                UnitOption("Chaplain", category, 60),
                UnitOption("Librarian", category, 65)
            )
            UnitCategory.BATTLELINE -> listOf(
                UnitOption("Intercessor Squad", category, 80),
                UnitOption("Tactical Squad", category, 140)
            )
            UnitCategory.INFANTRY -> listOf(
                UnitOption("Assault Intercessors", category, 75),
                UnitOption("Terminator Squad", category, 170),
                UnitOption("Infernus Squad", category, 90)
            )
            UnitCategory.VEHICLE_TRANSPORT -> listOf(
                UnitOption("Rhino", category, 75),
                UnitOption("Impulsor", category, 80),
                UnitOption("Predator", category, 130)
            )
        }
        Faction.TYRANIDS -> when (category) {
            UnitCategory.EPIC_HERO -> listOf(UnitOption("The Swarmlord", category, 240))
            UnitCategory.CHARACTER -> listOf(
                UnitOption("Hive Tyrant", category, 235),
                UnitOption("Neurotyrant", category, 105)
            )
            UnitCategory.BATTLELINE -> listOf(
                UnitOption("Termagants", category, 60),
                UnitOption("Hormagaunts", category, 65)
            )
            UnitCategory.INFANTRY -> listOf(
                UnitOption("Genestealers", category, 150),
                UnitOption("Tyranid Warriors", category, 65)
            )
            UnitCategory.VEHICLE_TRANSPORT -> listOf(
                UnitOption("Carnifex", category, 125),
                UnitOption("Exocrine", category, 135)
            )
        }
        Faction.ORKS -> when (category) {
            UnitCategory.EPIC_HERO -> listOf(UnitOption("Ghazghkull Thraka", category, 235))
            UnitCategory.CHARACTER -> listOf(
                UnitOption("Warboss", category, 75),
                UnitOption("Weirdboy", category, 55)
            )
            UnitCategory.BATTLELINE -> listOf(UnitOption("Boyz", category, 80))
            UnitCategory.INFANTRY -> listOf(
                UnitOption("Nobz", category, 105),
                UnitOption("Meganobz", category, 100)
            )
            UnitCategory.VEHICLE_TRANSPORT -> listOf(
                UnitOption("Trukk", category, 65),
                UnitOption("Battlewagon", category, 160)
            )
        }
        Faction.ASTRA_MILITARUM -> when (category) {
            UnitCategory.EPIC_HERO -> listOf(UnitOption("Lord Solar Leontus", category, 125))
            UnitCategory.CHARACTER -> listOf(
                UnitOption("Cadian Command Squad", category, 65),
                UnitOption("Commissar", category, 30)
            )
            UnitCategory.BATTLELINE -> listOf(
                UnitOption("Cadian Shock Troops", category, 65),
                UnitOption("Death Korps of Krieg", category, 65)
            )
            UnitCategory.INFANTRY -> listOf(
                UnitOption("Kasrkin", category, 110),
                UnitOption("Tempestus Scions", category, 100)
            )
            UnitCategory.VEHICLE_TRANSPORT -> listOf(
                UnitOption("Leman Russ", category, 170),
                UnitOption("Chimera", category, 70),
                UnitOption("Rogal Dorn", category, 240)
            )
        }
    }
}
