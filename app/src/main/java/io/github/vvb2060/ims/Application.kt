package io.github.vvb2060.ims

import android.app.Application

class Application : Application() {

    override fun onTerminate() {
        super.onTerminate()
        LogcatRepository.stopAndClear()
    }
}

// Modified by pengyuw96 for Carrier IMS NoAds (2026-12-14).
