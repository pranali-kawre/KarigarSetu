package com.example.karigarsetu.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.google.firebase.auth.FirebaseAuth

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