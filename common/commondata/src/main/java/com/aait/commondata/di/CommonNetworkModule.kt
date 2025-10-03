package com.aait.commondata.di

import com.aait.commondata.remote.CommonEndPoint
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CommonNetworkModule {

    @Singleton
    @Provides
    fun providesUserEndPoint(retrofit: Retrofit): CommonEndPoint {
        return retrofit.create(CommonEndPoint::class.java)
    }

}