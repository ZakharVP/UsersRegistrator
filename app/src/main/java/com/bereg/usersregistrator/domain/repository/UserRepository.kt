package com.bereg.usersregistrator.domain.repository

import com.bereg.usersregistrator.domain.model.User

interface UserRepository {
    suspend fun registerUser(user: User): Boolean
    suspend fun getUserByEmail(email: String): User?
}