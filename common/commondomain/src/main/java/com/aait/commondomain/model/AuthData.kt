package com.aait.commondomain.model

import com.coredomain.entity.SocketData
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AuthData(
    @SerialName("id") val id: Int? = null,
    @SerialName("name") val name: String? = null,
    @SerialName("image") val image: String? = null,
    @SerialName("phone") val phone: String? = null,
    @SerialName("email") val email: String? = null,
    @SerialName("lang") val lang: String? = null,
    @SerialName("type") val type: String? = null,
    @SerialName("token") val token: String? = null,
) {
    fun mapToSocketData(): SocketData {
        return SocketData(
            id = this.id.toString(),
            name = this.name,
            type = this.type,
            avatar = this.image
        )
    }
}