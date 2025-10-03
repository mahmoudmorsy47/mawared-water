package com.aait.coreui.base.util

import android.util.Log
import com.aait.coreui.R
import com.coredomain.entity.BaseResponse
import com.coredomain.util.DataState
import com.coredomain.util.NetworkExceptions

interface NetworkExtensionsActions {
    fun onLoad(showLoading: Boolean) {

    }

    fun onCommonError(exceptionMsgId: Int) {

    }

    fun onWorkingTime() {

    }

    fun onShowSuccessToast(msg: String?) {

    }

    fun onFail(msg: String?) {

    }

    fun authorizationFail() {

    }

    fun block() {

    }

    fun authorizationNeedActive(msg: String) {

    }
}

fun <T> DataState<T>.applyCommonSideEffects(
    networkExtensionsActions: NetworkExtensionsActions,
    showLoading: Boolean = true,
    showSuccessToast: Boolean = false,
    cancelNotActive: Boolean = false,
    onSuccess: (T) -> Unit = {},
) {
    when (this) {
        is DataState.Loading -> {
            if (showLoading) networkExtensionsActions.onLoad(true)
        }

        is DataState.Success -> {
            networkExtensionsActions.onLoad(false)
            val msg = (data as BaseResponse<*>).msg
            when ((data as BaseResponse<*>).success) {
                true -> {
                    if (showSuccessToast) networkExtensionsActions.onShowSuccessToast(msg)
                    onSuccess(this.data)
                }

//                NEED_ACTIVATE -> {
//                    networkExtensionsActions.authorizationNeedActive(msg)
//                }
//
//                UN_AUTH -> {
//                    networkExtensionsActions.authorizationFail()
//                }
//
//                BLOCK -> {
//                    networkExtensionsActions.block()
//                }

                false -> {
//                    if ((data as BaseResponse<*>).key == NOT_ACTIVE && cancelNotActive) {
//                        if (showSuccessToast) networkExtensionsActions.onShowSuccessToast(msg)
//                        onSuccess(this.data)
//                    } else {
                    networkExtensionsActions.onFail(msg)
//                    }
                }

                else -> {
                    Log.i(
                        "applyCommonSideEffects",
                        "applyCommonSideEffects: ${(data as BaseResponse<*>).key}"
                    )
                    networkExtensionsActions.onCommonError(R.string.something_went_wrong)
                }
            }
        }

        is DataState.Error -> {
            networkExtensionsActions.onLoad(false)
            handleError(networkExtensionsActions, throwable)
        }

        DataState.Idle -> {
            networkExtensionsActions.onLoad(false)
        }
    }
}

fun handleError(
    networkExtensionsActions: NetworkExtensionsActions,
    throwable: Throwable,
) {
    when (throwable) {
        is NetworkExceptions.AuthorizationException -> {
            networkExtensionsActions.authorizationFail()
        }

        is NetworkExceptions.NeedActiveException -> {
            networkExtensionsActions.authorizationNeedActive(throwable.msg)
        }

        is NetworkExceptions.ConnectionException -> {
            networkExtensionsActions.onCommonError(R.string.no_internet_connection)
        }

        is NetworkExceptions.CustomException -> {
            networkExtensionsActions.onFail(throwable.msg)
        }

        else -> {
            networkExtensionsActions.onCommonError(throwable.getIsCommonException())
        }
    }
}
