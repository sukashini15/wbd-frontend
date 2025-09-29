package com.example.watermonitoringsystem.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.watermonitoringsystem.ViewModel.SymptomApiViewModel
import com.example.watermonitoringsystem.datamodel.Symptom
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportSymptomsScreen(
    viewModel: SymptomApiViewModel,
    navController: NavController,
    userId: String
) {
    val symptoms = viewModel.symptoms
    var age by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        containerColor = Color.White
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = "Select Your Symptoms",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF0D47A1),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                items(symptoms) { symptom ->
                    SymptomCard(
                        symptom = symptom,
                        onClick = { viewModel.toggleSymptomSelection(symptom.id) }
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Age input
            OutlinedTextField(
                value = age,
                onValueChange = { age = it },
                label = { Text("Age of Patient") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF1976D2),
                    unfocusedBorderColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Duration input
            OutlinedTextField(
                value = duration,
                onValueChange = { duration = it },
                label = { Text("Duration of Symptoms (days)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF1976D2),
                    unfocusedBorderColor = Color.Black
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val ageInt = age.toIntOrNull() ?: 0
                    val durationInt = duration.toIntOrNull() ?: 0

                    viewModel.submitSymptoms(userId, ageInt, durationInt) { result ->
                        scope.launch {
                            snackbarHostState.showSnackbar(result)
                            kotlinx.coroutines.delay(2000)
                            navController.popBackStack()
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Submit")
            }

        }
    }
}

@Composable
fun SymptomCard(symptom: Symptom, onClick: () -> Unit) {
    val targetColor = if (symptom.isSelected) Color(0xFFBBDEFB) else Color(0xFFF5F5F5)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clickable { onClick() },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .background(targetColor)
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Check,
                contentDescription = "icon",
                tint = Color(0xFF1976D2)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = symptom.name,
                fontSize = 16.sp,
                fontWeight = if (symptom.isSelected) FontWeight.Bold else FontWeight.Normal,
                color = Color(0xFF0D47A1)
            )
        }
    }
}
