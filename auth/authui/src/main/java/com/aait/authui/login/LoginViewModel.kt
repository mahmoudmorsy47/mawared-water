package com.aait.authui.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aait.authdomain.model.LoginModel
import com.aait.authdomain.usecase.LoginUseCase
import com.aait.commondomain.model.AuthData
import com.aait.coreui.util.toJson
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
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val preferenceRepository: PreferenceRepository
) : ViewModel() {


    private val _loginResponse = Channel<DataState<LoginModel>>()
    val loginResponse = _loginResponse.receiveAsFlow()


    fun login(phone: String) {
        viewModelScope.launch {
            loginUseCase(phone).collectLatest {
                _loginResponse.send(it)
            }
        }
    }

    suspend fun saveUserData(authData: AuthData) {
        viewModelScope.async {
            preferenceRepository.setIsLogin(true)
            preferenceRepository.setToken(authData.token ?: "")
            preferenceRepository.setUserData(authData.toJson())
            preferenceRepository.setSocketData(authData.mapToSocketData().toJson())
        }.await()
    }
}