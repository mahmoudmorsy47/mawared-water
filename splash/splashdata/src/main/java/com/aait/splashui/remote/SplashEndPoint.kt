package com.aait.splashui.remote

import com.aait.commondata.util.NetworkEndPointConstants
import com.aait.splashdomain.model.IntroResponse
import com.coredomain.entity.BaseResponse
import retrofit2.http.GET

interface SplashEndPoint {

    @GET(NetworkEndPointConstants.INTRO)
    suspend fun onGetIntro(): BaseResponse<IntroResponse>
}