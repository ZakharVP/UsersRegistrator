package com.bereg.usersregistrator.presentation.view

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.bereg.usersregistrator.databinding.ActivityMainBinding
import com.bereg.usersregistrator.presentation.viewmodel.UserViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val userViewModel: UserViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.saveButton.setOnClickListener {
            lifecycleScope.launch {
                saveUserData()
            }
        }
    }

    private suspend fun saveUserData() {
        val name = binding.nameField.text.toString().trim()
        val email = binding.emailField.text.toString().trim()
        val password = binding.passwordField.text.toString().trim()
        val confirmPassword = binding.passwordFieldTwo.text.toString().trim()

        val errorMessage = userViewModel.getValidationMessage(name, email, password, confirmPassword)
        if (errorMessage != null) {
            showToastOnMainThread(errorMessage)
            return
        }

        when (userViewModel.registerUser(name, email, password, confirmPassword)) {
            true -> {
                showToastOnMainThread("Данные успешно сохранены")
                clearFields()
            }
            false -> showToastOnMainThread("Пользователь с таким email уже существует")
        }
    }

    private fun clearFields() {
        binding.nameField.text.clear()
        binding.emailField.text.clear()
        binding.passwordField.text.clear()
        binding.passwordFieldTwo.text.clear()
    }

    private suspend fun showToastOnMainThread(message: String) {
        withContext(Dispatchers.Main) {
            showToast(message)
        }
    }

    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}