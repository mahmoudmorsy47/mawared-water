package com.coredomain.usecase.socket

import com.coredomain.repo.SocketRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ConnectSocketUseCase @Inject constructor(private val socketRepository: SocketRepository) {
    operator fun invoke(): Flow<Boolean> = socketRepository.connectToSocket()
}