package com.bereg.usersregistrator.data.repository

import android.util.Log
import com.bereg.usersregistrator.data.local.UserDao
import com.bereg.usersregistrator.data.local.UserEntity
import com.bereg.usersregistrator.domain.model.User
import com.bereg.usersregistrator.domain.repository.UserRepository

class UserRepositoryImpl(private val userDao: UserDao) : UserRepository {
    override suspend fun registerUser(user: User): Boolean {
        println("Trying to register user with email: ${user.email}")
        val existingUser = userDao.getUserByEmail(user.email)
        Log.d("registerUser", "Existing user: $existingUser")

        if (existingUser != null) {
            Log.d("registerUser", "User already exists")
            return false
        }

        return try {
            val userEntity = UserEntity(
                name = user.name,
                email = user.email,
                password = user.password
            )
            userDao.insertUser(userEntity)
            Log.d("registerUser", "User registered successfully")
            true
        } catch (e: Exception) {
            Log.e("registerUser", "Registration failed", e)
            false
        }
    }

    override suspend fun getUserByEmail(email: String): User? {
        return userDao.getUserByEmail(email)?.let { entity ->
            User(
                name = entity.name,
                email = entity.email,
                password = entity.password
            )
        }
    }
}