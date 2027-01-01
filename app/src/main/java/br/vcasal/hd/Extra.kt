package br.vcasal.hd

import android.app.admin.DeviceAdminReceiver
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build

class Admin : DeviceAdminReceiver()

class Boot : BroadcastReceiver() {
    override fun onReceive(c: Context, i: Intent?) {
        val s = Intent(c, Bot::class.java)
        runCatching { if (Build.VERSION.SDK_INT >= 26) c.startForegroundService(s) else c.startService(s) }
    }
}

class Inst : BroadcastReceiver() {
    override fun onReceive(c: Context, i: Intent?) {}
}