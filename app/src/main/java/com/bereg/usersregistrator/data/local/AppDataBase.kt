package com.bereg.usersregistrator.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [UserEntity::class], version = 3)
abstract class AppDataBase : RoomDatabase() {
    abstract fun userDao(): UserDao
}