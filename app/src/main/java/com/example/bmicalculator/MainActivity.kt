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
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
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
    var bmiResult by remember { mutableStateOf("") }
    var bmiCategory by remember { mutableStateOf("") }
    var categoryColor by remember { mutableStateOf(Color.Black) }
    Column(

        modifier = modifier.padding(20.dp),


    ) {
        Text(
            text = "BMI Calculator",
            style = MaterialTheme.typography.headlineLarge,


        )
        OutlinedTextField(
            value = height,
            onValueChange = {height = it},
            label =  {Text("Height (cm)")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)


        )
        Spacer(modifier = Modifier.height(20.dp))



        OutlinedTextField(
            value = weight,
            onValueChange = {weight = it},
            label = {Text("Weight (kg)")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            if (height.isNotBlank() && weight.isNotBlank()) {
                val heightCm = height.toDouble()
                val weightKg = weight.toDouble()
                val heightM = heightCm / 100
                val bmi = weightKg / (heightM * heightM)
                bmiResult = "%.1f".format(bmi)
                bmiCategory = when {
                    bmi < 18.5 -> "Underweight"
                    bmi < 25 -> "Normal"
                    bmi < 30 -> "Overweight"
                    else -> "Obese"


                }
                categoryColor = when {
                    bmi < 18.5 -> Color(0xFF2196F3)
                    bmi < 25 -> Color(0xFF4CAF50)
                    bmi < 30 -> Color(0xFFFF9800)
                    else -> Color(0xFFF44336)

                }

            }




        })
        {
            Text("Calculate")
        }
        Spacer(modifier = Modifier.height(20.dp))

        Text("Your Bmi: $bmiResult")
        Text(
            text =  bmiCategory,
            style = MaterialTheme.typography.headlineMedium,
            color = categoryColor


        )

    }





}

