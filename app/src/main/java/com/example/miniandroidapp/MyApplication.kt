package com.example.miniandroidapp

import android.app.Application
import com.example.miniandroidapp.di.databaseModule
import com.example.miniandroidapp.di.networkModule
import com.example.miniandroidapp.di.repositoryModule
import com.example.miniandroidapp.di.sessionModule
import com.example.miniandroidapp.di.useCaseModule
import com.example.miniandroidapp.di.viewModelModule
import com.example.miniandroidapp.utils.IdleTimerHelper
import org.koin.android.ext.android.get
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger(Level.NONE)
            androidContext(this@MyApplication)
            modules(
                listOf(
                    databaseModule,
                    networkModule,
                    repositoryModule,
                    useCaseModule,
                    viewModelModule,
                    sessionModule
                )
            )
        }
        IdleTimerHelper.init(this,get())
    }
}
