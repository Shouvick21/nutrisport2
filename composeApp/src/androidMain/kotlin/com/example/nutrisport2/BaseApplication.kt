package com.example.nutrisport2

import android.app.Application
import com.di.app.initKoin
import com.mmk.kmpnotifier.notification.NotifierManager
import com.mmk.kmpnotifier.notification.configuration.NotificationPlatformConfiguration
import dev.gitlive.firebase.Firebase
import dev.gitlive.firebase.initialize
import io.kotzilla.sdk.analytics.koin.analytics
import org.koin.android.ext.koin.androidContext

class BaseApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        initKoin(
            config = {
                androidContext(this@BaseApplication)
                analytics {
                    setApiKey("ktz-sdk-TXddjNWE9tUbaf6bQ1gGMj7FKbyfD--JGqhTqRR4mQs")
                    setVersion("1.0")
                }
            }
        )
        Firebase.initialize(context = this)
        NotifierManager.initialize(
            configuration = NotificationPlatformConfiguration.Android(
                notificationIconResId = R.drawable.ic_launcher_foreground,
                showPushNotification = true,
            )
        )


    }
}