package com.aait.commondata.di

import android.content.Context
import com.aait.commondata.remote.CommonEndPoint
import com.aait.commondata.repository_impl.CommonRepositoryImpl
import com.aait.commondomain.repository.CommonRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {


    @Provides
    @Singleton
    fun provideCommonRepository(
        commonEndPoint: CommonEndPoint
    ): CommonRepository {
        return CommonRepositoryImpl(commonEndPoint)
    }

}