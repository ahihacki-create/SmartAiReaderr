package com.smartaiscreenreader.app.service

import android.app.Service
import android.content.Intent
import android.os.IBinder

class FloatingAiWindowService : Service() {
    override fun onBind(intent: Intent?): IBinder? = null
}
