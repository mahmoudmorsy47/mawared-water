package com.aait.commondata.repository_impl

import com.aait.commondata.remote.CommonEndPoint
import com.aait.commondomain.repository.CommonRepository
import com.coredata.remote.safeApiCall
import javax.inject.Inject

class CommonRepositoryImpl @Inject constructor(private val commonEndPoint: CommonEndPoint) :
    CommonRepository {

    override suspend fun getCountries() = safeApiCall {
        commonEndPoint.getCountries()
    }


    override suspend fun getWallet() = safeApiCall {
        commonEndPoint.getWallet()
    }
}