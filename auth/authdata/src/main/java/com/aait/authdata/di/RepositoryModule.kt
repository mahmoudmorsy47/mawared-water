package com.aait.authdata.di

import com.aait.authdata.remote.endpoint.AuthEndPoint
import com.aait.authdata.repo_impl.AuthRepositoryImpl
import com.aait.authdomain.repo.AuthRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {


    @Provides
    @Singleton
    fun provideAuthRepo(
        authEndPoint: AuthEndPoint
    ): AuthRepository = AuthRepositoryImpl(
        authEndPoint
    )


}