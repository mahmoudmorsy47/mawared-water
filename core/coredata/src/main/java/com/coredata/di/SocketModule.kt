package com.coredata.di

import com.coredata.di.StringsModule.SocketBaseUrl
import com.coredata.repo_impl.SocketRepositoryImpl
import com.coredomain.repo.PreferenceRepository
import com.coredomain.repo.SocketRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SocketModule {

    @Provides
    @Singleton
    fun provideSocketRepository(
        @SocketBaseUrl socketBaseUrl: String,
        preferenceRepository: PreferenceRepository
    ): SocketRepository = SocketRepositoryImpl(socketBaseUrl, preferenceRepository)
}