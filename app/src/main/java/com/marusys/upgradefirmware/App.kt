package com.marusys.upgradefirmware

import android.app.Application
import com.marusys.upgradefirmware.ui.theme.DownloadingManager

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        DownloadingManager.create(this@App)
    }
}