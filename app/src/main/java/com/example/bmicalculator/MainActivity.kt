package com.example.bmicalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bmicalculator.ui.theme.BMICalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BMICalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BMICalculatorScreen(
                        modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
@Composable
fun BMICalculatorScreen (modifier: Modifier = Modifier) {
    var height by remember { mutableStateOf("") }
    var weight by remember { mutableStateOf("") }
    Column(
        modifier = modifier.padding(20.dp),


    ) {
        Text(
            text = "BMI Calculator",
            style = MaterialTheme.typography.headlineLarge
        )
        OutlinedTextField(
            value = height,
            onValueChange = {height = it},
            label =  {Text("Height (cm)")}


        )
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { }) {
            Text("Calculate")
        }

        OutlinedTextField(
            value = weight,
            onValueChange = {weight = it},
            label = {Text("Weight (kg)")}
        )
    }



}

