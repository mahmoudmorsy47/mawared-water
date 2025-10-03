package com.aait.splashui.intro

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aait.splashdomain.model.IntroResponse
import com.aait.splashdomain.usecase.IntroUseCase
import com.coredomain.entity.BaseResponse
import com.coredomain.util.DataState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class IntroViewModel @Inject constructor(
    private val introUseCase: IntroUseCase
) : ViewModel() {

    var currentPosition = 0

    init {
        intro()
    }

    private val _introResponse =
        MutableStateFlow<DataState<BaseResponse<IntroResponse>>>(DataState.Idle)
    val introResponse: MutableStateFlow<DataState<BaseResponse<IntroResponse>>>
        get() = _introResponse

    fun intro() {
        viewModelScope.launch {
            introUseCase.invoke().collectLatest {
                _introResponse.value = it
            }
        }
    }
}
