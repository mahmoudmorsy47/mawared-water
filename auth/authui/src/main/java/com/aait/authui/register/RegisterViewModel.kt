package com.aait.authui.register

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aait.authdomain.model.CitiesModel
import com.aait.authdomain.repo.AuthRepository
import com.aait.coreui.util.fromJson
import com.aait.coreui.util.toJson
import com.coredomain.entity.RegisterModel
import com.coredomain.entity.UserData
import com.coredomain.repo.PreferenceRepository
import com.coredomain.util.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RegisterViewModel @Inject constructor(
    private val authRepository: AuthRepository,
    private val preferenceRepository: PreferenceRepository
) : ViewModel() {

    var cities: List<CitiesModel.Data> = emptyList()
    var cityId = 0

    init {
        getCities()
    }

    private val _registerResponse = Channel<DataState<RegisterModel>>()
    val registerResponse = _registerResponse.receiveAsFlow()


    fun register(
        name: String,
        email: String?,
    ) {
        viewModelScope.launch {
            authRepository.register(name, email, cityId.toString()).collectLatest {
                _registerResponse.send(it)
            }
        }
    }


    private val _citiesResponse =
        MutableStateFlow<DataState<CitiesModel>>(DataState.Idle)
    val citiesResponse = _citiesResponse.asStateFlow()

    private fun getCities() {
        viewModelScope.launch {
            authRepository.cities().collectLatest {
                _citiesResponse.value = it
            }
        }
    }

    suspend fun saveUserData(name: String?, email: String?) {
        viewModelScope.async {
            val user = preferenceRepository.getUserData().first().takeIf { it.isNotEmpty() }
                ?.fromJson<UserData.Data>()
            val updatedUser = user?.copy(user = user.user?.copy(name = name, email = email))
            preferenceRepository.setIsLogin(true)
            preferenceRepository.setUserData(updatedUser.toJson())
        }.await()
    }
}