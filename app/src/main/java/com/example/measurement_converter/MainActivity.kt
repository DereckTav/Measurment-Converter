package com.example.measurement_converter

import android.icu.text.DisplayContext
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.measurement_converter.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        val view =binding.root
        setContentView(view)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        selectMMRadio()

        // stop after 6 integers are entered

        binding.key1.setOnClickListener {
            updateInput(1)
        }

        binding.key2.setOnClickListener {
            updateInput(2)
        }

        binding.key3.setOnClickListener {
            updateInput(3)
        }

        binding.key4.setOnClickListener {
            updateInput(4)
        }

        binding.key5.setOnClickListener {
            updateInput(5)
        }

        binding.key6.setOnClickListener {
            updateInput(6)
        }

        binding.key7.setOnClickListener {
            updateInput(7)
        }

        binding.key8.setOnClickListener {
            updateInput(8)
        }

        binding.key9.setOnClickListener {
            updateInput(9)
        }

        binding.key0.setOnClickListener {
            updateInput(0)
        }

        binding.keyDel.setOnClickListener {
            deleteLastInput()
        }

        binding.keyEnter.setOnClickListener {
            evaluateInput()
        }

        binding.mm.setOnCheckedChangeListener { buttonView, isChecked ->
            clearResult()
        }

        binding.ft.setOnCheckedChangeListener { buttonView, isChecked ->
            clearResult()
        }

        binding.cm.setOnCheckedChangeListener { buttonView, isChecked ->
            clearResult()
        }
    }

    fun updateInput(num: Int) {
        var input = binding.inputText.text

        clearResult()

        if (input.length >= 6) {
             Toast.makeText(this, "You have reached max input", Toast.LENGTH_SHORT).show()
            return
        }

        input = "$input$num"

        binding.inputText.text = input
        binding.waitText.hint = input + "_"
    }

    fun clearResult() {
        if (!binding.result.text.isEmpty()) {
            binding.result.text = ""
        }
    }

    fun deleteLastInput() {
        var input = binding.inputText.text

        input = input.dropLast(1)

        binding.inputText.text = input
        binding.waitText.hint = "$input" + "_"
    }

    fun evaluateInput() {
        val input = binding.inputText.text
        val inches = input.toString().toInt()

        binding.inputText.text = ""
        binding.waitText.hint = "_"

        if (binding.mm.isChecked) {
            val mm = inches * 25.4
            binding.result.text = mm.toString()
        }

        if (binding.ft.isChecked) {
            val feet = inches / 12
            binding.result.text = feet.toString()
        }

        if (binding.cm.isChecked) {
            val cm = inches * 2.54
            binding.result.text = cm.toString()
        }
    }


    fun selectMMRadio() {
        binding.measurements.check(R.id.mm)
    }


}