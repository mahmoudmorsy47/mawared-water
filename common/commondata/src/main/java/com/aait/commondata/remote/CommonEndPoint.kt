package com.aait.commondata.remote

import com.aait.commondomain.model.WalletModel
import com.coredomain.entity.BaseResponse
import com.coredomain.entity.countries.CountryModel
import retrofit2.http.GET

interface CommonEndPoint {

    @GET("countries")
    suspend fun getCountries(): BaseResponse<List<CountryModel>>

    @GET("user/wallet")
    suspend fun getWallet(): WalletModel
}