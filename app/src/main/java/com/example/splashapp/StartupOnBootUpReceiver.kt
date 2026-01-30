package com.example.splashapp

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class StartupOnBootUpReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        Log.e("StartupOnBootUpReceiver", "${intent.action}")
        if (Intent.ACTION_BOOT_COMPLETED == intent.action) {
            val intent = Intent(Intent.ACTION_MAIN)
            intent
                .setClassName("com.dobryicoffee.launcher", "com.dobryicoffee.launcher.ui.root.RootActivity")
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            Log.e("PackageInstaller", "intent")
            context.startActivity(intent)
            /*val activity = context as Activity
            activity.finishAffinity()*/
        }

        if (Intent.ACTION_LOCKED_BOOT_COMPLETED == intent.action) {
            Log.e("StartupOnBootUpReceiver", "ACTION_LOCKED_BOOT_COMPLETED")
        }
    }
}
