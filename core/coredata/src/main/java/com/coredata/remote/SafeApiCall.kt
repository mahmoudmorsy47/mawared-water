package com.coredata.remote

import com.coredata.util.NetworkConstants.NETWORK_TIMEOUT
import com.coredomain.entity.ErrorResponse
import com.coredomain.util.DataState
import com.coredomain.util.NetworkExceptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.withTimeout
import kotlinx.serialization.json.Json
import retrofit2.HttpException
import java.io.IOException
import java.net.UnknownHostException

suspend fun <T> safeApiCall(
    apiCall: suspend () -> T
): Flow<DataState<T>> = flow {
    withTimeout(NETWORK_TIMEOUT) {
        val response = apiCall.invoke()
        emit(handleSuccess(response))
    }
}.onStart {
    emit(DataState.Loading)
}.catch {
    emit(handleError(it))
}.flowOn(Dispatchers.IO)

fun <T> handleSuccess(response: T): DataState<T> {
    if (response != null) return DataState.Success(response)
    return DataState.Error(NetworkExceptions.UnknownException)
}

fun <T> handleError(it: Throwable): DataState<T> {
    it.printStackTrace()
    return when (it) {
        is TimeoutCancellationException -> {
            DataState.Error(NetworkExceptions.TimeoutException)
        }

        is UnknownHostException -> {
            DataState.Error(NetworkExceptions.ConnectionException)
        }

        is IOException -> {
            DataState.Error(NetworkExceptions.UnknownException)
        }

        is HttpException -> {
            DataState.Error(convertErrorBody(it))
        }

        else -> {
            DataState.Error(NetworkExceptions.UnknownException)
        }
    }
}


fun convertErrorBody(throwable: HttpException): Exception {
    return try {
        val errorBody = throwable.response()?.errorBody()?.string()

        if (!errorBody.isNullOrBlank()) {
            val response: ErrorResponse =
                Json { ignoreUnknownKeys = true }.decodeFromString(errorBody)
            val errorMessage = response.message ?: "حدث خطأ غير معروف"
            NetworkExceptions.CustomException(errorMessage)
        } else {
            NetworkExceptions.UnknownException
        }
    } catch (e: Exception) {
        NetworkExceptions.UnknownException
    }
}