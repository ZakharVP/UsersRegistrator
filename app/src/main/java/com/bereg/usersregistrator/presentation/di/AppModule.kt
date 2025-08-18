package com.bereg.usersregistrator.presentation.di

import androidx.room.Room
import com.bereg.usersregistrator.data.local.AppDataBase
import com.bereg.usersregistrator.data.repository.UserRepositoryImpl
import com.bereg.usersregistrator.domain.repository.UserRepository
import com.bereg.usersregistrator.domain.usecase.UserUseCase
import com.bereg.usersregistrator.presentation.viewmodel.UserViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single {
        Room.databaseBuilder(
            androidContext(),
            AppDataBase::class.java,
            "user-database"
        )
            .build()
    }
    single { get<AppDataBase>().userDao() }
    single<UserRepository> { UserRepositoryImpl(get()) }
    single { UserUseCase(get()) }
    viewModel { UserViewModel(get()) }
}
