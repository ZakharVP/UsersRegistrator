package com.bereg.usersregistrator.domain.usecase

import com.bereg.usersregistrator.domain.repository.UserRepository
import com.bereg.usersregistrator.domain.model.User

class UserUseCase(private val repository: UserRepository) {
    suspend fun registerUser(user: User): Boolean {
        return repository.registerUser(user)
    }
}