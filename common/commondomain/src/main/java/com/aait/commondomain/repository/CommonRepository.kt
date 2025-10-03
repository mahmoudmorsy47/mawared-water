package com.aait.commondomain.repository

import com.aait.commondomain.model.WalletModel
import com.coredomain.entity.BaseResponse
import com.coredomain.entity.countries.CountryModel
import com.coredomain.util.DataState
import kotlinx.coroutines.flow.Flow


interface CommonRepository {
    suspend fun getCountries(): Flow<DataState<BaseResponse<List<CountryModel>>>>
    suspend fun getWallet(): Flow<DataState<WalletModel>>


}