package com.aait.authui.activation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aait.authdomain.usecase.ActivateUseCase
import com.aait.commondomain.repository.CommonRepository
import com.aait.coreui.util.toJson
import com.coredomain.entity.UserData
import com.coredomain.repo.PreferenceRepository
import com.coredomain.util.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ActivationViewModel @Inject constructor(
    private val preferenceRepository: PreferenceRepository,
    private val activateUseCase: ActivateUseCase,
    private val commonRepository: CommonRepository
) : ViewModel() {

    var deviceId = ""


    private val _activateResponse =
        Channel<DataState<UserData>>()
    val activateResponse = _activateResponse.receiveAsFlow()


    fun activate(
        mobile: String, otpCode: String
    ) {
        viewModelScope.launch {
            activateUseCase(mobile, otpCode).collectLatest {
                _activateResponse.send(it)
            }
        }
    }

//    private val _resendCodeResponse =
//        Channel<DataState<BaseResponse<AnyResponse>>>()
//    val resendCodeResponse = _resendCodeResponse.receiveAsFlow()


//    fun resendCode(
//        phone: String,
//        countryCode: String,
//    ) {
//        viewModelScope.launch {
//            commonRepository.resendCode(phone, countryCode).collectLatest {
//                _resendCodeResponse.send(it)
//            }
//        }
//    }

    suspend fun saveToken(token: String?) {
        viewModelScope.async {
            token?.let { preferenceRepository.setToken(it) }
        }.await()
    }

    suspend fun saveUserData(authData: UserData.Data?) {
        viewModelScope.async {
            preferenceRepository.setIsLogin(true)
            preferenceRepository.setToken(authData?.accessToken ?: "")
            preferenceRepository.setUserData(authData.toJson())
        }.await()
    }
}