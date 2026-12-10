package com.example.karigarsetu.di

import com.example.karigarsetu.data.repository.AuthRepository
import com.example.karigarsetu.data.repository.impl.AuthRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import com.example.karigarsetu.data.repository.FeedRepository
import com.example.karigarsetu.data.repository.impl.FeedRepositoryImpl
import com.example.karigarsetu.data.repository.ProductRepository
import com.example.karigarsetu.data.repository.impl.ProductRepositoryImpl




@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule{

    @Binds
    abstract fun bindAuthRepository(authRepositoryImpl: AuthRepositoryImpl): AuthRepository

    @Binds
    abstract fun bindFeedRepository(feedRepositoryImpl: FeedRepositoryImpl): FeedRepository

    @Binds
    abstract fun bindMyWorkshopRepository(productRepositoryImpl: ProductRepositoryImpl): ProductRepository


}