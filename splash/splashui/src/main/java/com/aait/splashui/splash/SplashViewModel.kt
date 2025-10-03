package com.aait.splashui.splash

import androidx.lifecycle.ViewModel
import com.coredomain.repo.PreferenceRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor(
    private val preferenceRepository: PreferenceRepository
) : ViewModel() {

    suspend fun isFirstTime(): Boolean {
        return preferenceRepository.getIsFirstTime().first()
    }

    suspend fun isLogin(): Boolean {
        return preferenceRepository.getIsLogin().first()
    }
}