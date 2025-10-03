package com.aait.authdomain.usecase

import com.aait.authdomain.repo.AuthRepository
import com.aait.commondomain.exceptions.ValidationException
import com.coredomain.entity.UserData
import com.coredomain.util.DataState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ActivateUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    operator fun invoke(
        mobile: String, otpCode: String?
    ): Flow<DataState<UserData>> = flow {

        if (otpCode.isNullOrEmpty() || otpCode.length < 4) {
            emit(DataState.Error(ValidationException.InValidVerificationCodeException))
        } else {
            emitAll(
                authRepository.verifyMobile(
                    mobile, otpCode
                )
            )
        }
    }
}