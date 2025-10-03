package com.aait.base.fcm

import android.app.Notification
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.media.RingtoneManager
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.navigation.NavDeepLinkBuilder
import com.aait.base.App
import com.aait.base.fcm.NotificationKey.ACCEPT_JOIN_REQUEST
import com.aait.base.fcm.NotificationKey.ACCOUNT_BLOCK
import com.aait.base.fcm.NotificationKey.ACCOUNT_DELETED
import com.aait.coreui.ui.AuthActivity
import com.aait.coreui.ui.MainActivity
import com.aait.coreui.util.Constants
import com.aait.coreui.util.fromJson
import com.aait.coreui.util.toJson
import app.mawared.alhayat.R
import com.coredomain.repo.PreferenceRepository
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import org.greenrobot.eventbus.EventBus
import javax.inject.Inject
import kotlin.random.Random

@AndroidEntryPoint
class FirebaseMessagingReceiver : FirebaseMessagingService() {

    private lateinit var notificationManager: NotificationManager

    @Inject
    lateinit var preferenceRepository: PreferenceRepository

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)

        Log.i("TAG", "onMessageReceived: " + remoteMessage.data)
        Log.i("TAG", "onMessageReceived: " + remoteMessage.notification)

        if (remoteMessage.data.isNotEmpty()) {
            EventBus.getDefault().post(remoteMessage.data)
            displayNotification(remoteMessage.data)
        }
    }

    override fun onNewToken(token: String) {
        super.onNewToken(token)

        runBlocking(Dispatchers.IO) { preferenceRepository.setFirebaseToken(token) }
    }

    private fun displayNotification(data: MutableMap<String, String>) {
        var title: String?
        var message: String?

        val notificationItem = data.toJson().fromJson<NotificationItem>()

        CoroutineScope(Dispatchers.IO).launch {
            if (preferenceRepository.getLanguage().first() == Constants.ARABIC) {
                title = notificationItem.title ?: ""
                message = notificationItem.messageAr ?: ""
            } else {
                title = notificationItem.title ?: ""
                message = notificationItem.messageEn ?: ""
            }

            showNotification(
                title = title,
                message = message,
                pendingIntent = getPendingIntent(notificationItem)
            )
        }
    }

    private fun getPendingIntent(notificationItem: NotificationItem): PendingIntent {
        return when (notificationItem.type) {
            ACCOUNT_BLOCK, ACCOUNT_DELETED, ACCEPT_JOIN_REQUEST -> {
                runBlocking {
                    preferenceRepository.onLogout()
                }

                navigateToAuthIntent()
            }

            else -> navigateToHomeIntent()
        }
    }

    private fun navigateToHomeIntent(): PendingIntent {
        return NavDeepLinkBuilder(applicationContext)
            .setGraph(R.navigation.main_nav)
            .setComponentName(MainActivity::class.java)
//            .setDestination(com.aait.navigation.R.id.homeContainerFragment)
            .createPendingIntent()
    }

    private fun navigateToAuthIntent(): PendingIntent {
        val intent = Intent(applicationContext, AuthActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        return PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
    }

    private fun showNotification(title: String?, message: String?, pendingIntent: PendingIntent) {
        val builder = NotificationCompat.Builder(applicationContext, App.CHANNEL_ID)
            .setContentTitle(title)
            .setContentText(message)
            .setSmallIcon(R.drawable.ic_logo)
            .setDefaults(Notification.DEFAULT_LIGHTS)
            .setAutoCancel(true)
            .setSound(RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION))
            .setContentIntent(pendingIntent)

        notificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        notificationManager.notify(Random(10000).nextInt(), builder.build())
    }
}