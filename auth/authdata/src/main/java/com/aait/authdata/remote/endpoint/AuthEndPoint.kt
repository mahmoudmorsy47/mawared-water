package com.aait.authdata.remote.endpoint

import com.aait.authdomain.model.CitiesModel
import com.aait.authdomain.model.LoginModel
import com.coredomain.entity.BaseResponse
import com.coredomain.entity.RegisterModel
import com.coredomain.entity.UserData
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.POST

interface AuthEndPoint {


    @POST("auth/otp-verify")
    @FormUrlEncoded
    suspend fun verifyMobile(
        @Field("mobile") mobile: String,
        @Field("otp_code") otpCode: String
    ): UserData

    @POST("auth/otp-login")
    @FormUrlEncoded
    suspend fun login(
        @Field("mobile") mobile: String
    ): LoginModel

    @POST("auth/otp-register")
    @FormUrlEncoded
    suspend fun register(
        @Field("name") name: String,
        @Field("email") email: String?,
        @Field("city_id") cityId: String?
    ): RegisterModel

    @POST("auth/logout")
    suspend fun logout(): BaseResponse<Unit>

    @GET("settings/cities")
    suspend fun cities(): CitiesModel
}