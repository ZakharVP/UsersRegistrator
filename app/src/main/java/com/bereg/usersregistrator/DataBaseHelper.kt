package com.bereg.usersregistrator

import android.content.Context
import androidx.room.Room

object DataBaseHelper {
    private var instance: AppDataBase? = null

    fun getDataBase(context: Context): AppDataBase {
        if (instance == null) {
            instance = Room.databaseBuilder(
                context.applicationContext,
                AppDataBase::class.java,
                "user-database"
            ).build()
        }
        return instance!!
    }
}