package com.coredomain.usecase.socket

import com.coredomain.repo.SocketRepository
import javax.inject.Inject

class OpenChannelSocketUseCase @Inject constructor(private val socketRepository: SocketRepository) {
    operator fun invoke(key: String) = socketRepository.openChannel(key)
}