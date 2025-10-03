package com.aait.commonui.language

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.coredomain.repo.PreferenceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LanguageViewModel @Inject constructor(
    private val preferenceRepository: PreferenceRepository
) : ViewModel() {

    private val _langObserver = MutableStateFlow("")
    val langObserver = _langObserver.asStateFlow()

    fun getLanguage() {
        viewModelScope.launch {
            _langObserver.value = preferenceRepository.getLanguage().first()
        }
    }

    suspend fun setLanguage(lang: String) {
        viewModelScope.async {
            preferenceRepository.setLanguage(lang)
        }.await()
    }

    suspend fun setIsFirstTime(isFirstTime: Boolean) {
        viewModelScope.async {
            preferenceRepository.setIsFirstTime(isFirstTime)
        }.await()
    }
}