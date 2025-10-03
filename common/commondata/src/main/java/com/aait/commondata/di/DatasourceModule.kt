package com.aait.commondata.di

import com.aait.commondata.datasource.CommonDataSource
import com.aait.commondata.datasource.CommonDatasourceImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DatasourceModule {


    @Provides
    @Singleton
    fun provideCommonDataSource(
    ): CommonDataSource {
        return CommonDatasourceImpl(
        )
    }

}