package com.example.notisample.ui.notif

import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.NotificationManager.*
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.util.Log
import androidx.core.app.NotificationCompat
import com.example.notisample.MainActivity
import com.example.notisample.R
import com.example.notisample.TAG
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@SuppressLint("StaticFieldLeak")
object ViewModelImpl {

    val scope : CoroutineScope by lazy { CoroutineScope(
        Dispatchers.Main
    ) }
    const val NORMAL_ID = "normal"
    private const val CHANNEL_NAME = "常规呢"
    val channel = NotificationChannel(NORMAL_ID, CHANNEL_NAME, IMPORTANCE_DEFAULT)

    const val HIGH_ID = "highID"
    lateinit var context: Context
    lateinit var nm: NotificationManager
    fun init(ctx: Context) {
        context = ctx.applicationContext
        nm = context.getSystemService(NotificationManager::class.java)
    }

    private fun checkChannel() {
        if (nm.getNotificationChannel(NORMAL_ID) == null) {
            nm.createNotificationChannel(channel)
        }
        if (nm.getNotificationChannel(HIGH_ID) == null) {
            val highChannel = NotificationChannel(HIGH_ID, "high", IMPORTANCE_HIGH)
            nm.createNotificationChannel(highChannel)
        }
    }

    fun sendBaseNotif() {
        checkChannel()
        val baseNotif = NotificationCompat.Builder(context, NORMAL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("Base Notif")
            .setContentText("基础通知内容")
            .build()
        Log.i("df", "sendBaseNotif: channelID= ${baseNotif.channelId}, $baseNotif. ")
        nm.notify(1, baseNotif)
    }

    // 有FullScreenIntent 且 high优先级 的通知将直接弹出
    fun sendFullScreenNotif(delay: Long = 1) {
        checkChannel()
        Log.i("df", "000000000----------------sendFullScreenNotif: delay= $delay")
        val pi = PendingIntent.getActivity(
            context, 1,
            Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        val fullScreenNotif = NotificationCompat.Builder(context, HIGH_ID) // high
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("FullScreen Notif")
            .setContentText("全屏通知内容.文案长一点，达到两行的效果吧。")
            .setFullScreenIntent(pi, true) // 有FSI
            .build()
        scope.launch {
            Log.i(TAG, "sendFullScreenNotif: delay= $delay")
            delay(delay)
            nm.notify(2, fullScreenNotif)
        }
    }
}