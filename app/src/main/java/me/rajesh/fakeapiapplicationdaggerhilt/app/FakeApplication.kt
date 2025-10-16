package me.rajesh.fakeapiapplicationdaggerhilt.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp


@HiltAndroidApp
class FakeApplication: Application() {

    override fun onCreate() {
        super.onCreate()
    }
}