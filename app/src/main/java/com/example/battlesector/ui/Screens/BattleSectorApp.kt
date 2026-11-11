package com.example.battlesector.ui.screens

import androidx.activity.ComponentActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.example.battlesector.Battle
import com.example.battlesector.BattleStorage
import com.example.battlesector.Screen
import com.example.battlesector.database.AddUnitResult
import com.example.battlesector.database.ArmyList
import com.example.battlesector.database.ArmyStorage
import com.example.battlesector.database.Faction
import com.example.battlesector.database.UnitCategory
import com.example.battlesector.database.UnitOption
import com.example.battlesector.database.updateArmyUnit
import com.example.battlesector.ui.components.AppBlack

@Composable
fun BattleSectorApp() {
    val context = LocalContext.current

    var screen by remember {
        mutableStateOf(Screen.HOME)
    }

    // Load saved army lists.
    val armies = remember {
        mutableStateListOf<ArmyList?>().apply {
            addAll(ArmyStorage.loadAll(context))
        }
    }

    // Load saved battle results.
    val battles = remember {
        mutableStateListOf<Battle>().apply {
            addAll(BattleStorage.load(context))
        }
    }

    var selectedArmyIndex by remember {
        mutableStateOf(0)
    }

    var selectedFaction by remember {
        mutableStateOf<Faction?>(null)
    }

    var selectedCategory by remember {
        mutableStateOf(UnitCategory.EPIC_HERO)
    }

    var currentArmy by remember {
        mutableStateOf(
            ArmyList(
                name = "Army list name",
                faction = Faction.SPACE_MARINES,
                pointLimit = 2000
            )
        )
    }

    // Save the current roster to its selected slot.
    fun saveCurrentArmy() {
        armies[selectedArmyIndex] = currentArmy
        ArmyStorage.save(
            context,
            selectedArmyIndex,
            currentArmy
        )
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            background = AppBlack,
            surface = AppBlack
        )
    ) {
        Box(
            Modifier
                .fillMaxSize()
                .background(AppBlack)
        ) {
            when (screen) {

                Screen.HOME -> {
                    HomeScreen {
                        screen = Screen.MENU
                    }
                }

                Screen.MENU -> {
                    MenuScreen(
                        onArmies = {
                            screen = Screen.ARMIES
                        },
                        onBattles = {
                            screen = Screen.BATTLES
                        },
                        onBack = {
                            screen = Screen.HOME
                        },
                        onExit = {
                            (context as? ComponentActivity)?.finish()
                        }
                    )
                }

                Screen.ARMIES -> {
                    ArmyScreen(
                        armies = armies,
                        onBack = {
                            screen = Screen.MENU
                        },

                        // Start creating a new army in this slot.
                        onCreateArmy = { index ->
                            selectedArmyIndex = index

                            currentArmy = ArmyList(
                                name = "Army list name",
                                faction = Faction.SPACE_MARINES,
                                pointLimit = 2000
                            )

                            selectedFaction = null
                            selectedCategory = UnitCategory.EPIC_HERO

                            // Clear the selected slot until the new army
                            // has a name and faction.
                            armies[index] = null
                            ArmyStorage.save(context, index, null)

                            screen = Screen.ARMY_NAME
                        },

                        // Existing armies open directly in the roster.
                        onArmySelected = { index ->
                            val savedArmy = armies[index]

                            if (savedArmy != null) {
                                selectedArmyIndex = index
                                currentArmy = savedArmy
                                selectedFaction = savedArmy.faction
                                selectedCategory = UnitCategory.EPIC_HERO

                                screen = Screen.UNIT_SELECTION
                            }
                        }
                    )
                }

                // This screen is only used when creating an army.
                Screen.ARMY_NAME -> {
                    ArmyNameScreen(
                        initialName = currentArmy.name,
                        onBack = {
                            screen = Screen.ARMIES
                        },
                        onContinue = { name ->
                            currentArmy = currentArmy.copy(
                                name = name
                            )

                            // Next, choose the faction once.
                            screen = Screen.FACTION
                        }
                    )
                }

                // Faction selection is only part of initial setup.
                Screen.FACTION -> {
                    FactionScreen(
                        onBack = {
                            screen = Screen.ARMY_NAME
                        },
                        onFactionSelected = { faction ->
                            selectedFaction = faction
                            selectedCategory = UnitCategory.EPIC_HERO

                            currentArmy = currentArmy.copy(
                                faction = faction,
                                units = emptyList()
                            )

                            // Save the newly created army immediately.
                            saveCurrentArmy()

                            // Go straight to the roster builder.
                            screen = Screen.UNIT_SELECTION
                        }
                    )
                }

                // The builder displays all categories itself.
                // There is no separate category-selection screen.
                Screen.UNIT_CATEGORIES -> {
                    selectedCategory = UnitCategory.EPIC_HERO
                    screen = Screen.UNIT_SELECTION
                }

                Screen.UNIT_SELECTION -> {
                    val faction = selectedFaction

                    if (faction != null) {
                        UnitSelectionScreen(
                            faction = faction,
                            category = selectedCategory,
                            army = currentArmy,

                            // Close the builder and return to Army Lists.
                            // The roster is saved before leaving.
                            onBack = {
                                saveCurrentArmy()
                                screen = Screen.ARMIES
                            },

                            onUnitClick = {
                                    unit: UnitOption,
                                    delta: Int ->

                                val (updatedArmy, result) =
                                    updateArmyUnit(
                                        army = currentArmy,
                                        unit = unit,
                                        delta = delta
                                    )

                                when (result) {
                                    AddUnitResult.ADDED,
                                    AddUnitResult.REMOVED -> {
                                        currentArmy = updatedArmy
                                        saveCurrentArmy()
                                    }

                                    AddUnitResult.UNIT_COPY_LIMIT,
                                    AddUnitResult.EPIC_HERO_LIMIT,
                                    AddUnitResult.CHARACTER_LIMIT,
                                    AddUnitResult.POINT_LIMIT -> {
                                        // The selection is rejected.
                                        // Keep the existing roster unchanged.
                                    }
                                }
                            }
                        )
                    } else {
                        // Defensive fallback if no faction is available.
                        screen = Screen.ARMIES
                    }
                }

                Screen.BATTLES -> {
                    BattleScreen(
                        battles = battles,
                        onBack = {
                            screen = Screen.MENU
                        },
                        onBattleChanged = { index, battle ->
                            if (index in battles.indices) {
                                battles[index] = battle
                                BattleStorage.save(context, battles)
                            }
                        }
                    )
                }
            }
        }
    }
}

