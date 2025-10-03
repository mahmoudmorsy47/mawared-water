package com.homedata.di

import com.homedata.remote.HomeEndPoint
import com.homedata.repo_impl.HomeRepositoryImpl
import com.homedomain.repository.HomeRepository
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
    fun provideHomeRepo(
        homeEndPoint: HomeEndPoint
    ): HomeRepository = HomeRepositoryImpl(
        homeEndPoint
    )


}