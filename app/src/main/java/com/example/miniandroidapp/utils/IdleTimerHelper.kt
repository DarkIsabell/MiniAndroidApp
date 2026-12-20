package com.example.miniandroidapp.utils


import android.app.Application
import android.content.Intent
import android.os.SystemClock
import androidx.annotation.MainThread
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.ProcessLifecycleOwner
import com.example.miniandroidapp.domain.usecase.UserUseCase
import com.example.miniandroidapp.ui.login.LoginActivity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.lang.ref.WeakReference
import kotlin.time.Duration.Companion.milliseconds

object IdleTimerHelper : DefaultLifecycleObserver {
    private const val IDLE_TIMEOUT_MS = 180_000L

    private val scope = CoroutineScope(
        SupervisorJob() + Dispatchers.Main.immediate
    )

    private var timerJob: Job? = null

    private var applicationRef: WeakReference<Application>? = null
    private var userUseCase: UserUseCase? = null

    private var isInitialized = false
    private var isSessionActive = false
    private var isLoggingOut = false

    private var lastInteractionTime = 0L

    @MainThread
    fun init(
        application: Application,
        userUseCase: UserUseCase
    ) {
        if (isInitialized) {
            return
        }

        applicationRef = WeakReference(application)
        this.userUseCase = userUseCase

        ProcessLifecycleOwner.get()
            .lifecycle
            .addObserver(this)

        isInitialized = true
    }

    @MainThread
    fun startSession() {
        if (!isInitialized) {
            return
        }

        isSessionActive = true
        isLoggingOut = false

        lastInteractionTime = SystemClock.elapsedRealtime()

        startTimerForRemaining()
    }

    @MainThread
    fun stopSession() {
        isSessionActive = false
        isLoggingOut = false

        timerJob?.cancel()
        timerJob = null
    }

    @MainThread
    fun resetTimer() {
        if (!isSessionActive || isLoggingOut) return

        lastInteractionTime = SystemClock.elapsedRealtime()

        startTimerForRemaining()
    }

    @MainThread
    private fun startTimerForRemaining() {
        if (!isSessionActive || isLoggingOut) return

        timerJob?.cancel()
        timerJob = null

        val elapsed = SystemClock.elapsedRealtime() - lastInteractionTime
        val remaining = IDLE_TIMEOUT_MS - elapsed


        if (remaining <= 0L) {
            triggerLogout()
            return
        }

        timerJob = scope.launch {
            delay(remaining.milliseconds)

            if (!isSessionActive || isLoggingOut) return@launch

            val currentElapsed =
                SystemClock.elapsedRealtime() - lastInteractionTime

            if (currentElapsed >= IDLE_TIMEOUT_MS) {
                triggerLogout()
            } else {
                startTimerForRemaining()
            }
        }
    }

    override fun onStart(owner: LifecycleOwner) {
        super.onStart(owner)

        // Recalculate elapsed time, including time spent in background.
        if (isSessionActive && !isLoggingOut) {
            startTimerForRemaining()
        }
    }

    @MainThread
    private fun triggerLogout() {
        if (!isSessionActive || isLoggingOut) return

        isLoggingOut = true
        isSessionActive = false

        timerJob?.cancel()
        timerJob = null

        scope.launch {
            try {
                withContext(Dispatchers.IO) {
                    userUseCase?.logoutUser()
                }
            } catch (_: Exception) {
            } finally {
                redirectToLogin()
            }
        }
    }

    @MainThread
    private fun redirectToLogin() {
        val application = applicationRef?.get() ?: return

        val intent = Intent(
            application,
            LoginActivity::class.java
        ).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                    Intent.FLAG_ACTIVITY_CLEAR_TASK
        }

        application.startActivity(intent)
    }
}
