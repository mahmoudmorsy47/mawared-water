package com.aait.authdata.repo_impl

import com.aait.authdata.remote.endpoint.AuthEndPoint
import com.aait.authdomain.repo.AuthRepository
import com.coredata.remote.safeApiCall
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authEndPoints: AuthEndPoint
) : AuthRepository {

    override suspend fun verifyMobile(mobile: String, otpCode: String) = safeApiCall {
        authEndPoints.verifyMobile(mobile, otpCode)
    }

    override suspend fun login(mobile: String) = safeApiCall {
        authEndPoints.login(mobile)
    }

    override suspend fun register(name: String, email: String?, cityId: String?) = safeApiCall {
        authEndPoints.register(name, email, cityId)
    }

    override suspend fun logout() = safeApiCall {
        authEndPoints.logout()
    }

    override suspend fun cities() = safeApiCall {
        authEndPoints.cities()
    }
}