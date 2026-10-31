package com.example.karigarsetu.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.example.karigarsetu.data.repository.AuthRepositoryImpl
import com.google.firebase.auth.FirebaseAuth
import com.example.karigarsetu.data.repository.AuthRepository
import javax.inject.Inject

@InstallIn(SingletonComponent::class)
@Module
object FirebaseModule {
    @Provides
    @Singleton
    fun provideFirebaseAuth(): FirebaseAuth {
        return FirebaseAuth.getInstance()

    }

//    @Provides
//    @Singleton
//    fun provideAuthRepository(auth: FirebaseAuth): AuthRepository{
//        return AuthRepositoryImpl(auth)
//    }
}