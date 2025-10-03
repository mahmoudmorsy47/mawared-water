package com.aait.authdata.di

import com.aait.authdata.remote.endpoint.AuthEndPoint
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AuthNetworkModule {

    @Singleton
    @Provides
    fun providesAuthApi(retrofit: Retrofit): AuthEndPoint {
        return retrofit.create(AuthEndPoint::class.java)
    }

}