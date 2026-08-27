package com.example.exercicio2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.exercicio2.databinding.ActivityMainBinding
import kotlin.math.pow


private lateinit var binding: ActivityMainBinding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btCalc.setOnClickListener {
            calcularIMC()
         }
    }
    private fun calcularIMC(){
        val peso = binding.EditPeso.text.toString().toFloatOrNull()
        val altura = binding.Editaltura.text.toString().toFloatOrNull()

        if (peso != null && altura != null && altura > 0){
            val imc = peso / (altura).pow(2)
            val imcResultado = String.format("%.2f" , imc)

            val imcCategoria = when {
                imc <18.5 -> "Abaixo do peso"
                imc <24.9 -> "Peso normal"
                imc <29.9 -> "Sobrepeso"
                imc <34.9 -> "Obesidade Grau I"
                imc <40.0 -> "Obesidade Grau II"

                else -> "Obesidade Grau III"
            }

            binding.txtResultado.text = "IMC: $imcResultado\nCategoria: $imcCategoria"
        }else{
            binding.txtResultado.text = "Entrada Inválida"
        }
    }
}