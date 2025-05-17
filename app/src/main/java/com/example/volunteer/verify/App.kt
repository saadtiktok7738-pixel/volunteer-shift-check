package com.example.volunteer.verify

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("volunteer-shift-check", "engine ready=$ok ($message)") }
    }
}
