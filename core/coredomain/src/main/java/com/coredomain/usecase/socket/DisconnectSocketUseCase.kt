package com.coredomain.usecase.socket

import com.coredomain.repo.SocketRepository
import javax.inject.Inject

class DisconnectSocketUseCase @Inject constructor(private val socketRepository: SocketRepository) {
    operator fun invoke(): Unit = socketRepository.disconnectSocket()
}