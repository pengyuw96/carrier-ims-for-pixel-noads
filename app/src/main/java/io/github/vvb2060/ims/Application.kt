package io.github.vvb2060.ims // Modified by pengyuw96 for Carrier IMS NoAds (2026-12-14).

import android.app.Application

class Application : Application() {

    override fun onTerminate() {
        super.onTerminate()
        LogcatRepository.stopAndClear()
    }
}
