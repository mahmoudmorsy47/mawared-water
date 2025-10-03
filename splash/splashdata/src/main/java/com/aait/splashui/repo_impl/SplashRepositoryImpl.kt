package com.aait.splashui.repo_impl

import com.aait.splashdomain.repo.SplashRepository
import com.aait.splashui.remote.SplashEndPoint
import com.coredata.remote.safeApiCall
import javax.inject.Inject

class SplashRepositoryImpl @Inject constructor(
    private val splashEndPoint: SplashEndPoint
) : SplashRepository {
    override suspend fun onGetIntro() = safeApiCall {
        splashEndPoint.onGetIntro()
    }
}