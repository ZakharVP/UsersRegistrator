package com.bereg.usersregistrator.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.bereg.usersregistrator.domain.model.User
import com.bereg.usersregistrator.domain.usecase.UserUseCase

class UserViewModel(private val useCase: UserUseCase) : ViewModel() {
    suspend fun registerUser(name: String, email: String, password: String, confirmPassword: String): Boolean {
        if (!validateFields(name, email, password, confirmPassword)) return false
        return useCase.registerUser(User(name, email, password))
    }

    private fun validateFields(name: String, email: String, password: String, confirmPassword: String): Boolean {
        return getValidationMessage(name, email, password, confirmPassword) == null
    }

    fun getValidationMessage(name: String, email: String, password: String, confirmPassword: String): String? {
        return when {
            name.isEmpty() || name.length > 35 -> "Имя должно содержать от 1 до 35 символов"
            !email.matches(Regex("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) -> "Введите корректный email"
            email.length > 50 -> "Email должен быть не длиннее 50 символов"
            password.length !in 5..64 -> "Пароль должен содержать от 5 до 64 символов"
            password != confirmPassword -> "Пароли не совпадают!"
            else -> null
        }
    }
}