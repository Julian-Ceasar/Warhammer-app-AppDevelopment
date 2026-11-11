package com.example.battlesector.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.battlesector.Header
import com.example.battlesector.ui.components.PrimaryButton

@Composable
fun ArmyNameScreen(
    initialName: String,
    onBack: () -> Unit,
    onContinue: (String) -> Unit
) {
    var name by rememberSaveable {
        mutableStateOf(
            if (initialName == "Army list name") "" else initialName
        )
    }

    Column(
        Modifier
            .fillMaxSize()
            .padding(horizontal = 23.dp)
    ) {
        Header(
            title = "Name Army",
            onBack = onBack
        )

        Spacer(
            Modifier.height(45.dp)
        )

        Text(
            text = "ARMY NAME",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(
            Modifier.height(10.dp)
        )

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = {
                Text("Enter army name")
            }
        )

        Spacer(
            Modifier.height(30.dp)
        )

        PrimaryButton(
            text = "Continue",
            onClick = {
                val finalName =
                    name.ifBlank { "Army list name" }

                onContinue(finalName)
            },
            width = 235.dp
        )

        Spacer(
            Modifier.weight(1f)
        )
    }
}

