package com.aait.splashdomain.repo

import com.aait.splashdomain.model.IntroResponse
import com.coredomain.entity.BaseResponse
import com.coredomain.util.DataState
import kotlinx.coroutines.flow.Flow

interface SplashRepository {

    suspend fun onGetIntro(): Flow<DataState<BaseResponse<IntroResponse>>>
}