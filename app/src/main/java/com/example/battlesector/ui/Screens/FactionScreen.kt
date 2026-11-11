package com.example.battlesector.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.battlesector.Header
import com.example.battlesector.ui.components.AppBlack
import com.example.battlesector.ui.components.AppRed
import com.example.battlesector.database.Faction

@Composable
fun FactionScreen(
    onBack: () -> Unit,
    onFactionSelected: (Faction) -> Unit
) {
    Column(
        Modifier.fillMaxSize()
    ) {
        Header(
            title = "Select Faction",
            onBack = onBack
        )

        Column(
            Modifier.padding(horizontal = 23.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Faction.entries.forEach { faction ->

                Column(
                    Modifier
                        .fillMaxWidth()
                        .height(58.dp)
                        .clip(
                            RoundedCornerShape(13.dp)
                        )
                        .background(AppRed)
                        .clickable {
                            onFactionSelected(faction)
                        }
                        .padding(horizontal = 18.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.Start
                ) {
                    Text(
                        text = faction.displayName,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = AppBlack
                    )
                }
            }
        }
    }
}

