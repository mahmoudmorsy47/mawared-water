package com.aait.authdomain.usecase

import com.aait.authdomain.model.LoginModel
import com.aait.authdomain.repo.AuthRepository
import com.aait.commondomain.exceptions.ValidationException
import com.aait.commondomain.util.CommonValidation.isValidPhone
import com.coredomain.util.DataState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(
        phone: String
    ): Flow<DataState<LoginModel>> = flow {

        if (!phone.isValidPhone()) {
            emit(DataState.Error(ValidationException.InValidPhoneException))
        } else {
            emitAll(authRepository.login(phone))
        }
    }
}