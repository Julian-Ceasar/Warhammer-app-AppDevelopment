package com.example.battlesector.database

enum class Faction(
    val displayName: String
) {
    SPACE_MARINES("Space Marines"),
    TYRANIDS("Tyranids"),
    ORKS("Orks"),
    ASTRA_MILITARUM("Astra Militarum")
}

enum class UnitCategory(
    val displayName: String
) {
    EPIC_HERO("Epic Hero"),
    CHARACTER("Character"),
    BATTLELINE("Battleline"),
    INFANTRY("Infantry"),
    VEHICLE_TRANSPORT("Vehicle & Transport")
}

data class UnitOption(
    val name: String,
    val category: UnitCategory,
    val points: Int = 0
)

data class SelectedUnit(
    val name: String,
    val category: UnitCategory,
    val points: Int,
    val count: Int = 1
) {
    val totalPoints: Int
        get() = points * count
}

data class ArmyList(
    val name: String,
    val faction: Faction,
    val pointLimit: Int = 2000,
    val units: List<SelectedUnit> = emptyList()
) {
    val totalPoints: Int
        get() = units.sumOf { it.totalPoints }

    val epicHeroCount: Int
        get() = units
            .filter { it.category == UnitCategory.EPIC_HERO }
            .sumOf { it.count }

    val characterCount: Int
        get() = units
            .filter {
                it.category == UnitCategory.CHARACTER ||
                        it.category == UnitCategory.EPIC_HERO
            }
            .sumOf { it.count }
}

