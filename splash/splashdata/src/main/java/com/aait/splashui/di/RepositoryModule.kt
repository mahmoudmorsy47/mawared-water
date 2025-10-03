package com.aait.splashui.di

import com.aait.splashdomain.repo.SplashRepository
import com.aait.splashui.remote.SplashEndPoint
import com.aait.splashui.repo_impl.SplashRepositoryImpl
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
    fun provideSplashRepository(
        splashEndPoint: SplashEndPoint
    ): SplashRepository = SplashRepositoryImpl(
        splashEndPoint
    )


}