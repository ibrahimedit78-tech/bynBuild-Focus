package com.focus.timemanager

import android.app.Application
import com.focus.timemanager.data.FocusRepository
import com.focus.timemanager.focus.FocusSessionManager

class FocusApp : Application() {
    lateinit var repository: FocusRepository
        private set

    override fun onCreate() {
        super.onCreate()
        instance = this
        repository = FocusRepository(applicationContext)
        FocusSessionManager.init(applicationContext, repository)
    }

    companion object {
        lateinit var instance: FocusApp
            private set
    }
}
