package com.aait.splashui.di

import com.aait.splashui.remote.SplashEndPoint
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SplashNetworkModule {

    @Singleton
    @Provides
    fun providesSplashEndPoint(retrofit: Retrofit): SplashEndPoint {
        return retrofit.create(SplashEndPoint::class.java)
    }

}