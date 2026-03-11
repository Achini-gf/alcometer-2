package com.achini.alcometer

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.achini.alcometer.databinding.ActivityMainBinding
import kotlin.math.max

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Button click
        binding.btnCalculate.setOnClickListener {
            calculateAlcohol()
        }
    }

    private fun calculateAlcohol() {
        val weight = binding.etWeight.text.toString().toDoubleOrNull() ?: return
        val bottles = binding.etBottles.text.toString().toIntOrNull() ?: return
        val hours = binding.etHours.text.toString().toIntOrNull() ?: return

        // Formula
        val litres = bottles * 0.33
        val grams = litres * 8 * 4.5
        val burning = weight / 10
        val gramsLeft = max(0.0, grams - burning * hours)

        val result = if (binding.rbMale.isChecked) {
            gramsLeft / (weight * 0.7)
        } else {
            gramsLeft / (weight * 0.6)
        }

        binding.tvResult.text = String.format("%.2f", result)


    }
}
