package com.example.battlesector.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.battlesector.Header
import com.example.battlesector.ui.components.PrimaryButton

@Composable
fun MenuScreen(onArmies: () -> Unit, onBattles: () -> Unit, onBack: () -> Unit, onExit: () -> Unit) {
    Column(Modifier.fillMaxSize()) {
        Header("Main Menu", onBack)
        Spacer(Modifier.weight(1f))
        Column(Modifier.padding(horizontal = 23.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            PrimaryButton("Army lists", onArmies)
            Spacer(Modifier.height(14.dp))
            PrimaryButton("Battle Log", onBattles)
            Spacer(Modifier.height(14.dp))
            PrimaryButton("Exit", onExit)
        }
        Spacer(Modifier.weight(1.2f))
    }
}