package com.coredata.repo_impl

import android.util.Log
import com.coredata.di.StringsModule.SocketBaseUrl
import com.coredomain.entity.SocketData
import com.coredomain.repo.PreferenceRepository
import com.coredomain.repo.SocketRepository
import com.coredomain.util.fromJson
import io.socket.client.IO
import io.socket.client.Socket
import io.socket.engineio.client.transports.WebSocket
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.json.JSONObject
import javax.inject.Inject

@OptIn(DelicateCoroutinesApi::class)
class SocketRepositoryImpl @Inject constructor(
    @SocketBaseUrl private val socketBaseUrl: String,
    private val preferenceRepository: PreferenceRepository
) : SocketRepository {

    private var socket: Socket? = null
    private val connectFlow = MutableStateFlow(false)
    private val messagesFlow = MutableStateFlow(Pair("", emptyList<String>()))

    private fun createSocket(): Socket {
        val authData = getAuthData(preferenceRepository)
        val opts = IO.Options().apply {
            transports = arrayOf(WebSocket.NAME)
            Log.e("TAG", "EVENT_SOCKET_DATA: $authData")
            query = "sender_id=${authData?.id}" +
                    "&sender_name=${authData?.name}" +
                    "&sender_type=${authData?.type}" +
                    "&avatar=${authData?.avatar}"
            secure = false
        }
        return IO.socket(socketBaseUrl, opts)
    }

    private fun getAuthData(preferenceRepository: PreferenceRepository): SocketData? {
        var socketData: SocketData? = null
        runBlocking(Dispatchers.IO) {
            preferenceRepository.getSocketData().first().takeIf { it.isNotEmpty() }?.let {
                socketData = it.fromJson()
            }
        }
        return socketData
    }

    private fun setupSocketListeners(socket: Socket) {
        socket.on(Socket.EVENT_CONNECT) {
            Log.e("TAG", "EVENT_CONNECT : ")
            GlobalScope.launch { connectFlow.emit(true) }
        }
        socket.on(Socket.EVENT_DISCONNECT) {
            Log.e("TAG", "EVENT_DISCONNECT : ")
            GlobalScope.launch { connectFlow.emit(false) }
        }
        socket.on(Socket.EVENT_CONNECT_ERROR) {
            Log.e("TAG", "EVENT_CONNECT_ERROR : ")
            connectToSocket()
        }
    }

    override fun connectToSocket(): Flow<Boolean> = flow {
        socket?.let {
            if (!it.connected()) it.connect()
            else GlobalScope.launch { connectFlow.emit(true) }
        } ?: run {
            socket = createSocket().apply {
                setupSocketListeners(this)
                connect()
            }
        }
        connectFlow.collect { emit(it) }
    }

    override fun disconnectSocket() {
        socket?.let {
            if (it.connected()) it.disconnect()
            GlobalScope.launch { messagesFlow.emit(Pair("", emptyList())) }
            socket = null
        }
    }

    override fun openChannel(channel: String) = flow {
        socket?.let { it ->
            it.off(channel)
            it.on(channel) {
                GlobalScope.launch {
                    it.map { it.toString() }.let { messagesFlow.emit(Pair(channel, it)) }
                }
            }
            messagesFlow.collect { emit(it) }
        }
    }

    override fun emit(type: String, data: MutableMap<Any, Any>) {
        socket?.let {
            if (it.connected()) it.emit(type, JSONObject(data.toMap()))
            else GlobalScope.launch {
                connectToSocket().collect { it1 ->
                    if (it1) it.emit(type, JSONObject(data as Map<*, *>))
                }
            }
        }
    }
}