package com.aait.splashdomain.usecase

import com.aait.splashdomain.repo.SplashRepository
import javax.inject.Inject

class IntroUseCase @Inject constructor(
    private val splashRepository: SplashRepository
) {
    suspend operator fun invoke() = splashRepository.onGetIntro()
}