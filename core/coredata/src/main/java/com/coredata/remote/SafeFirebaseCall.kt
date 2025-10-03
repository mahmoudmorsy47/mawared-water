package com.coredata.remote

import com.coredomain.util.DataState
import com.coredomain.util.FirebaseExceptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.withTimeout

suspend fun <T> safeFirebaseCall(
    apiCall: suspend () -> T
): Flow<DataState<T>> = flow {

    withTimeout(120000L) {
        val response = apiCall.invoke()
        if (response != null) {
            emit(DataState.Success(response))
        } else {
            emit(DataState.Error(FirebaseExceptions.UnknownException))
        }
    }
}.onStart {
    emit(DataState.Loading)
}.catch {
    emit(DataState.Error(it.cause ?: FirebaseExceptions.CustomException(it.message ?: "")))
}.flowOn(Dispatchers.IO)
