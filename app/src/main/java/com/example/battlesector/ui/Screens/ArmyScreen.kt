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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.battlesector.FactionTile
import com.example.battlesector.Header
import com.example.battlesector.database.ArmyList
import com.example.battlesector.ui.components.AppBlack
import com.example.battlesector.ui.components.AppRed
import com.example.battlesector.ui.components.AppWhite

@Composable
fun ArmyScreen(
    armies: List<ArmyList?>,
    onBack: () -> Unit,
    onArmySelected: (Int) -> Unit,
    onCreateArmy: (Int) -> Unit
) {
    Column(Modifier.fillMaxSize()) {
        Header(title = "Army Lists", onBack = onBack)

        Column(
            Modifier.padding(horizontal = 15.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            armies.forEachIndexed { index, army ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .height(66.dp)
                        .clip(RoundedCornerShape(11.dp))
                        .background(AppRed)
                        .clickable {
                            if (army == null) onCreateArmy(index) else onArmySelected(index)
                        }
                        .padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (army != null) {
                        FactionTile()
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(
                                army.name,
                                color = AppBlack,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "${army.faction.displayName} • ${army.totalPoints}/${army.pointLimit} pts",
                                color = AppBlack,
                                fontSize = 11.sp
                            )
                        }
                        Text("EDIT", color = AppBlack, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    } else {
                        Box(
                            Modifier
                                .width(40.dp)
                                .height(42.dp)
                                .clip(RoundedCornerShape(9.dp))
                                .background(AppBlack),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("+", color = AppWhite, fontSize = 27.sp)
                        }
                        Spacer(Modifier.width(12.dp))
                        Text(
                            "Create new army",
                            color = AppBlack,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
