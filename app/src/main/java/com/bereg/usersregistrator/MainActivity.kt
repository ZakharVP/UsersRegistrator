package com.bereg.usersregistrator

import android.app.Activity
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bereg.usersregistrator.databinding.ActivityMainBinding
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.util.regex.Pattern

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var database: AppDataBase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        database = DataBaseHelper.getDataBase(this)

        binding.saveButton.setOnClickListener {
            CoroutineScope(Dispatchers.IO).launch {
                saveUserData()
            }
        }
    }

    private suspend fun saveUserData() {
        if (!validateFields()) return

        val name = binding.nameField.text.toString().trim()
        val email = binding.emailField.text.toString().trim()
        val password = binding.passwordField.text.toString().trim()
        val login = binding.loginField.text.toString().trim()

        val existingUser = database.userDao().getUserByEmail(email)
        if (existingUser != null) {
            showToastOnMainThread("Пользователь с таким email уже зарегистрирован!")
            return
        }

        val user = User(
            name = name,
            email = email,
            login = login,
            password = password
        )

        database.userDao().insertUser(user)
        showToastOnMainThread("Данные успешно сохранены")
        clearFields()
    }

    private fun clearFields() {
        binding.nameField.text.clear()
        binding.emailField.text.clear()
        binding.loginField.text.clear()
        binding.passwordField.text.clear()
    }

    private suspend fun validateFields(): Boolean {

        val name = binding.nameField.text.toString().trim()
        val email = binding.emailField.text.toString().trim()
        val password = binding.passwordField.text.toString().trim()
        val login = binding.loginField.text.toString().trim()

        // Валидация имени
        if (name.isEmpty() || name.length > 35) {
            showToastOnMainThread("Имя должно содержать от 1 до 35 символов")
            return false
        }

        // Валидация email
        val emailPattern = "[a-zA-Z0-9._-]+@[a-z]+\\.+[a-z]+"
        if (email.isEmpty() || !Pattern.matches(emailPattern, email)) {
            showToastOnMainThread("Введите корректный email")
            return false
        }
        if (email.length > 50) {
            showToastOnMainThread("Email должен быть не длиннее 50 символов")
            return false
        }

        // Валидация пароля
        if (password.length < 5 || password.length > 64) {
            showToastOnMainThread("Пароль должен содержать от 5 до 64 символов")
            return false
        }

        return true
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