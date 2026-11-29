package com.example.costofelectricity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    ElectricityCost()
                }
            }
        }
    }
}

@Composable
fun ElectricityCost() {
    // State variables
    var consumptionInput by remember { mutableStateOf("") }
    var price by remember { mutableFloatStateOf(0f) }
    var reducedVat by remember { mutableStateOf(false) }


    val roundedPrice = (price * 100).roundToInt() / 100.0

    // Calculation
    val consumption = consumptionInput.toDoubleOrNull() ?: 0.0
    val vatPercent = if (reducedVat) 10 else 24
    val cost = consumption * roundedPrice
    val vat = cost * vatPercent / 100
    val payment = cost + vat

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text(
            text = "Cost of electricity",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        OutlinedTextField(
            value = consumptionInput,
            onValueChange = { consumptionInput = it.replace(',', '.') },
            label = { Text("Consumption in kWh") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Row(modifier = Modifier.padding(top = 16.dp, start = 8.dp)) {
            Text(text = "Price/kWh ")
            Text(text = String.format("%.2f", roundedPrice))
        }

        Slider(
            value = price,
            onValueChange = { price = it },
            valueRange = 0f..1f,
            modifier = Modifier.padding(horizontal = 8.dp)
        )

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = reducedVat,
                onCheckedChange = { reducedVat = it }
            )
            Text(text = "VAT 10%")
        }

        Surface(
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(top = 8.dp)
        ) {
            Text(
                text = "${payment.roundToInt()}€",
                color = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.padding(12.dp)
            )
        }
    }
}