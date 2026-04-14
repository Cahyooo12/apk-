package com.example.embege

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.widget.doAfterTextChanged
import com.example.embege.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    var name = ""
    var nim = ""
    var age = 0
    var IPK = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupStatusBar()
        setupIpkWatcher()
        setupButton()
    }

    private fun setupStatusBar() {
        window.statusBarColor = android.graphics.Color.parseColor("#FFFFFF")
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = true
    }

    private fun setupIpkWatcher() {
        binding.editTextIpk.doAfterTextChanged { text ->
            val ipk = text?.toString()?.toDoubleOrNull()
            binding.tilIpk.helperText = when {
                ipk == null -> null
                ipk >= 3.51 -> "★ Cumlaude"
                ipk >= 2.76 -> "Sangat Memuaskan"
                ipk >= 2.00 -> "Memuaskan"
                else -> null
            }
        }
    }

    private fun setupButton() {
        binding.buttonTampil.setOnClickListener { view ->
            if (validateInputs()) {
                name = binding.editTextNama.text.toString()
                nim = binding.editTextNim.text.toString()
                age = binding.editTextUsia.text.toString().toIntOrNull() ?: 0
                IPK = binding.editTextIpk.text.toString().toDoubleOrNull() ?: 0.0

                val textMessage = "Hello $name with NIM $nim, your age is $age and your IPK is $IPK"
                Toast.makeText(this@MainActivity, textMessage, Toast.LENGTH_LONG).show()

                Snackbar.make(view, "Data berhasil disimpan!", Snackbar.LENGTH_SHORT).show()

                binding.editTextNama.text?.clear()
                binding.editTextNim.text?.clear()
                binding.editTextUsia.text?.clear()
                binding.editTextIpk.text?.clear()
                
                binding.tilNama.error = null
                binding.tilNim.error = null
                binding.tilUsia.error = null
                binding.tilIpk.error = null
                
                binding.editTextNama.requestFocus()
            }
        }
    }

    private fun getKategori(ipk: Double): String = when {
        ipk >= 3.51 -> "Cumlaude"
        ipk >= 2.76 -> "Sangat Memuaskan"
        ipk >= 2.00 -> "Memuaskan"
        else -> "-"
    }

    private fun validateInputs(): Boolean {
        var isValid = true

        with(binding) {
            if (editTextNama.text.isNullOrBlank()) {
                tilNama.error = "Nama tidak boleh kosong"
                isValid = false
            } else {
                tilNama.error = null
            }

            if (editTextNim.text.isNullOrBlank()) {
                tilNim.error = "NIM tidak boleh kosong"
                isValid = false
            } else {
                tilNim.error = null
            }

            val usia = editTextUsia.text.toString().toIntOrNull()
            if (usia == null || usia !in 15..60) {
                tilUsia.error = "Usia valid: 15–60"
                isValid = false
            } else {
                tilUsia.error = null
            }

            val ipk = editTextIpk.text.toString().toDoubleOrNull()
            if (ipk == null || ipk !in 0.0..4.0) {
                tilIpk.error = "IPK harus 0.00–4.00"
                isValid = false
            } else {
                tilIpk.error = null
            }
        }

        return isValid
    }
}