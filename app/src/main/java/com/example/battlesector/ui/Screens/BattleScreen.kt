package com.example.battlesector.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.battlesector.Battle
import com.example.battlesector.Header
import com.example.battlesector.database.Faction
import com.example.battlesector.ui.components.AppBlack
import com.example.battlesector.ui.components.AppRed
import com.example.battlesector.ui.components.AppWhite

@Composable
fun BattleScreen(
    battles: List<Battle>,
    onBattleChanged: (Int, Battle) -> Unit,
    onBack: () -> Unit
) {
    var selectedIndex by remember { mutableStateOf<Int?>(null) }

    Column(Modifier.fillMaxSize()) {
        Header(title = "Battle Log", onBack = onBack)
        Column(
            Modifier.padding(horizontal = 15.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            battles.forEachIndexed { index, battle ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xFF222225))
                        .clickable { selectedIndex = index }
                        .padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FactionBadge(battle.leftFaction, Modifier.weight(1f))
                    Box(
                        Modifier
                            .weight(1.2f)
                            .height(54.dp)
                            .clip(RoundedCornerShape(9.dp))
                            .background(AppRed),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "${battle.left}  -  ${battle.right}",
                            color = AppBlack,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    FactionBadge(battle.rightFaction, Modifier.weight(1f))
                }
            }
        }
        Spacer(Modifier.weight(1f))
        Text(
            "Tap a match to choose factions or edit the score",
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
            color = Color.LightGray,
            textAlign = TextAlign.Center,
            fontSize = 12.sp
        )
    }

    selectedIndex?.let { index ->
        BattleEditDialog(
            initial = battles[index],
            onDismiss = { selectedIndex = null },
            onSave = { updated ->
                onBattleChanged(index, updated)
                selectedIndex = null
            }
        )
    }
}

@Composable
private fun FactionBadge(faction: Faction?, modifier: Modifier = Modifier) {
    val initials = when (faction) {
        Faction.SPACE_MARINES -> "SM"
        Faction.TYRANIDS -> "TY"
        Faction.ORKS -> "OR"
        Faction.ASTRA_MILITARUM -> "AM"
        null -> "?"
    }
    val label = faction?.displayName ?: "Choose faction"

    Column(
        modifier = modifier.padding(horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            Modifier
                .height(42.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(9.dp))
                .background(AppWhite),
            contentAlignment = Alignment.Center
        ) {
            Text(initials, color = AppBlack, fontSize = 18.sp, fontWeight = FontWeight.Black)
        }
        Text(
            label,
            color = AppWhite,
            fontSize = 9.sp,
            textAlign = TextAlign.Center,
            maxLines = 2
        )
    }
}

@Composable
private fun BattleEditDialog(
    initial: Battle,
    onDismiss: () -> Unit,
    onSave: (Battle) -> Unit
) {
    var leftScore by remember(initial) { mutableStateOf(initial.left.toString()) }
    var rightScore by remember(initial) { mutableStateOf(initial.right.toString()) }
    var leftFaction by remember(initial) { mutableStateOf(initial.leftFaction) }
    var rightFaction by remember(initial) { mutableStateOf(initial.rightFaction) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit battle") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Your faction", fontWeight = FontWeight.Bold)
                FactionDropdown(leftFaction, { leftFaction = it })
                Text("Opponent faction", fontWeight = FontWeight.Bold)
                FactionDropdown(rightFaction, { rightFaction = it })
                Row(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedTextField(
                        value = leftScore,
                        onValueChange = { leftScore = it.filter(Char::isDigit).take(3) },
                        label = { Text("Your score") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                    Text("-")
                    OutlinedTextField(
                        value = rightScore,
                        onValueChange = { rightScore = it.filter(Char::isDigit).take(3) },
                        label = { Text("Their score") },
                        modifier = Modifier.weight(1f),
                        singleLine = true
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onSave(
                        Battle(
                            left = leftScore.toIntOrNull() ?: 0,
                            right = rightScore.toIntOrNull() ?: 0,
                            leftFaction = leftFaction,
                            rightFaction = rightFaction
                        )
                    )
                }
            ) { Text("Save") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
private fun FactionDropdown(
    selected: Faction?,
    onSelected: (Faction) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        Text(
            selected?.displayName ?: "Select faction ▾",
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFF222225))
                .clickable { expanded = true }
                .padding(13.dp),
            color = AppWhite
        )
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            Faction.entries.forEach { faction ->
                DropdownMenuItem(
                    text = { Text(faction.displayName) },
                    onClick = {
                        onSelected(faction)
                        expanded = false
                    }
                )
            }
        }
    }
}
