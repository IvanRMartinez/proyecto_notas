package com.example.proyecto_notas.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.proyecto_notas.R

@Composable
fun NoteTypeScreen(navController: NavController, modifier: Modifier = Modifier) {
    var selectedOption by remember { mutableStateOf("") }
    val noteOption = stringResource(R.string.note_option)
    val taskOption = stringResource(R.string.task_option)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(stringResource(R.string.select_entry_type))
        Spacer(modifier = Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = selectedOption == noteOption,
                onClick = { selectedOption = noteOption }
            )
            Text(noteOption, modifier = Modifier.padding(start = 8.dp, end = 16.dp))
            RadioButton(
                selected = selectedOption == taskOption,
                onClick = { selectedOption = taskOption }
            )
            Text(taskOption, modifier = Modifier.padding(start = 8.dp))
        }
        Spacer(modifier = Modifier.height(32.dp))
        Button(
            onClick = {
                if (selectedOption == noteOption) {
                    navController.navigate("addNote")
                } else if (selectedOption == taskOption) {
                    navController.navigate("addTask")
                }
            },
            enabled = selectedOption.isNotEmpty()
        ) {
            Text(stringResource(R.string.accept_button))
        }
    }
}
