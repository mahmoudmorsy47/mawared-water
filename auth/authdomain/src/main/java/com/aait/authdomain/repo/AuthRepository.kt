package com.aait.authdomain.repo

import com.aait.authdomain.model.CitiesModel
import com.aait.authdomain.model.LoginModel
import com.coredomain.entity.BaseResponse
import com.coredomain.entity.RegisterModel
import com.coredomain.entity.UserData
import com.coredomain.util.DataState
import kotlinx.coroutines.flow.Flow

interface AuthRepository {

    suspend fun verifyMobile(mobile: String, otpCode: String): Flow<DataState<UserData>>
    suspend fun login(mobile: String): Flow<DataState<LoginModel>>
    suspend fun register(
        name: String,
        email: String?,
        cityId: String?
    ): Flow<DataState<RegisterModel>>

    suspend fun logout(): Flow<DataState<BaseResponse<Unit>>>
    suspend fun cities(): Flow<DataState<CitiesModel>>
}