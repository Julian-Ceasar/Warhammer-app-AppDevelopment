package com.example.battlesector

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.content.Context
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Close
import com.example.battlesector.ui.screens.BattleSectorApp
import com.example.battlesector.ui.components.AppBlack
import com.example.battlesector.ui.components.AppWhite
import com.example.battlesector.ui.components.DarkGray
import com.example.battlesector.ui.components.AppRed
import com.example.battlesector.database.Faction


enum class Screen {
    HOME,
    MENU,
    ARMIES,
    ARMY_NAME,
    FACTION,
    UNIT_CATEGORIES,
    UNIT_SELECTION,
    BATTLES
}

data class Battle(
    val left: Int = 0,
    val right: Int = 0,
    val leftFaction: Faction? = null,
    val rightFaction: Faction? = null
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { BattleSectorApp() }
    }
}


@Composable
fun Header(title: String, onBack: (() -> Unit)? = null) {
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            IconButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, "Back", tint = AppWhite) }
            Spacer(Modifier.width(4.dp))
        }
        Text(title, fontSize = 21.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        Box(Modifier.size(30.dp).clip(RoundedCornerShape(50)).background(DarkGray), contentAlignment = Alignment.Center) {
            Icon(Icons.Default.Person, "Profile", tint = AppWhite, modifier = Modifier.size(18.dp))
        }
    }
}

@Composable
fun FactionTile() {
    Box(Modifier.size(width = 40.dp, height = 52.dp).clip(RoundedCornerShape(10.dp)).background(AppWhite)) {
        // Diagonal divider matching the supplied mock-up.
        Box(Modifier.width(2.dp).height(62.dp).background(AppBlack).align(Alignment.Center).rotate(45f))
    }
}

@Composable
fun EditArmyDialog(initial: String, onDismiss: () -> Unit, onSave: (String) -> Unit) {
    var value by remember(initial) { mutableStateOf(initial) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit army list") },
        text = { OutlinedTextField(value, { value = it }, singleLine = true, label = { Text("Army name") }) },
        confirmButton = { TextButton(onClick = { onSave(value.ifBlank { "Army list name" }) }) { Text("Save") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}


@Composable
fun BattleRow(battle: Battle, onTap: () -> Unit) {
    Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text("SCORE", fontSize = 10.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(4.dp))
        Row(Modifier.fillMaxWidth().height(40.dp), verticalAlignment = Alignment.CenterVertically) {
            FactionTileSmall()
            Box(
                Modifier.weight(1f).fillMaxSize().background(AppRed).clickable(onClick = onTap),
                contentAlignment = Alignment.Center
            ) {
                Text("${battle.left} - ${battle.right}", fontSize = 17.sp, fontWeight = FontWeight.Bold)
            }
            FactionTileSmall()
        }
    }
}

@Composable
fun FactionTileSmall() {
    Box(Modifier.size(width = 40.dp, height = 40.dp).clip(RoundedCornerShape(9.dp)).background(AppWhite)) {
        Box(Modifier.width(2.dp).height(54.dp).background(AppBlack).align(Alignment.Center).rotate(45f))
    }
}

@Composable
fun ScoreDialog(battle: Battle, onDismiss: () -> Unit, onSave: (Int, Int) -> Unit) {
    var left by remember { mutableStateOf(battle.left.toString()) }
    var right by remember { mutableStateOf(battle.right.toString()) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Edit battle score") },
        text = {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(left, { left = it.filter(Char::isDigit).take(2) }, label = { Text("Left") }, modifier = Modifier.weight(1f), singleLine = true)
                Text("-", fontWeight = FontWeight.Bold)
                OutlinedTextField(right, { right = it.filter(Char::isDigit).take(2) }, label = { Text("Right") }, modifier = Modifier.weight(1f), singleLine = true)
            }
        },
        confirmButton = { TextButton(onClick = { onSave(left.toIntOrNull() ?: 0, right.toIntOrNull() ?: 0) }) { Text("Save") } },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}


