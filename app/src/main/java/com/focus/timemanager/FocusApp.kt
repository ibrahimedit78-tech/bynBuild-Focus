package com.focus.timemanager

import android.app.Application
import com.focus.timemanager.data.FocusRepository
import com.focus.timemanager.focus.FocusSessionManager
import java.io.File

class FocusApp : Application() {
    lateinit var repository: FocusRepository
        private set

    override fun onCreate() {
        super.onCreate()
        instance = this

        val defaultHandler = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            runCatching {
                File(filesDir, "last_crash.txt").writeText(
                    throwable.stackTraceToString(),
                    Charsets.UTF_8
                )
            }
            defaultHandler?.uncaughtException(thread, throwable)
        }

        repository = FocusRepository(applicationContext)
        FocusSessionManager.init(applicationContext, repository)
    }

    companion object {
        @Volatile
        lateinit var instance: FocusApp
            private set
    }
}
