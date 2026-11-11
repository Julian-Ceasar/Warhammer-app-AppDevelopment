package com.example.battlesector.database

enum class AddUnitResult {
    ADDED,
    REMOVED,
    UNIT_COPY_LIMIT,
    EPIC_HERO_LIMIT,
    CHARACTER_LIMIT,
    POINT_LIMIT
}

fun updateArmyUnit(
    army: ArmyList,
    unit: UnitOption,
    delta: Int = 1
): Pair<ArmyList, AddUnitResult> {
    if (delta == 0) return army to AddUnitResult.REMOVED

    val existing = army.units.find { it.name == unit.name }

    if (delta < 0) {
        if (existing == null) return army to AddUnitResult.REMOVED
        val updated = if (existing.count > 1) {
            army.units.map {
                if (it.name == unit.name) it.copy(count = it.count - 1) else it
            }
        } else {
            army.units.filterNot { it.name == unit.name }
        }
        return army.copy(units = updated) to AddUnitResult.REMOVED
    }

    if (unit.category == UnitCategory.EPIC_HERO) {
        if (existing != null) return army to AddUnitResult.UNIT_COPY_LIMIT
        if (army.epicHeroCount >= 1) return army to AddUnitResult.EPIC_HERO_LIMIT
    } else if (existing != null && existing.count >= 3) {
        return army to AddUnitResult.UNIT_COPY_LIMIT
    }

    if (
        unit.category == UnitCategory.CHARACTER ||
        unit.category == UnitCategory.EPIC_HERO
    ) {
        val newCharacterCount = army.characterCount + 1
        if (newCharacterCount > 3) return army to AddUnitResult.CHARACTER_LIMIT
    }

    if (army.totalPoints + unit.points > army.pointLimit) {
        return army to AddUnitResult.POINT_LIMIT
    }

    val updatedUnits = if (existing != null) {
        army.units.map {
            if (it.name == unit.name) it.copy(count = it.count + 1) else it
        }
    } else {
        army.units + SelectedUnit(
            name = unit.name,
            category = unit.category,
            points = unit.points,
            count = 1
        )
    }

    return army.copy(units = updatedUnits) to AddUnitResult.ADDED
}
