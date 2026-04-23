package com.example.controles

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModel
import com.example.controles.databinding.ActivityMainBinding

//class MainViewModel : ViewModel() {
//}
const val CONTADOR_KEY = "contador_key"
class MainActivity : AppCompatActivity() {

    private var contador: Int = 0
    private lateinit var binding: ActivityMainBinding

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
        contador = savedInstanceState?.getInt(CONTADOR_KEY) ?: 0
        binding.textView2.text = "Contador : $contador"
        binding.button2.setOnClickListener {
            contador += 1
            Toast.makeText(this@MainActivity, "$contador", Toast.LENGTH_SHORT).show()
        binding.textView2.text = "$contador"
        }


    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(CONTADOR_KEY, contador)
    }

}

