package com.mkp.submission

import android.app.Application
import com.mkp.submission.di.ScreenModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

class MainApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MainApplication)
            modules(ScreenModule())
        }
    }
}