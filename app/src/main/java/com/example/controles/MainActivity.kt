package com.example.controles

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModel
import com.example.controles.databinding.ActivityMainBinding
import androidx.lifecycle.SavedStateHandle

class MainViewModel(objeto : SavedStateHandle): ViewModel() {
     var contador: Int = 0

}
const val CONTADOR_KEY = "contador_key"
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Mostrar valor inicial desde ViewModel
        binding.textView2.text = "Contador : ${viewModel.contador}"

        binding.button2.setOnClickListener {
            viewModel.contador += 1

            Toast.makeText(this, "${viewModel.contador}", Toast.LENGTH_SHORT).show()

            binding.textView2.text = "Contador : ${viewModel.contador}"
        }
    }



    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(CONTADOR_KEY, viewModel.contador)
    }

}

