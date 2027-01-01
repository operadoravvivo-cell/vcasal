package br.vcasal.hd

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class Main : Activity() {
    private var requested = false
    private var started = false

    private fun perms(): Array<String> {
        val l = mutableListOf(Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO,
            Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION,
            Manifest.permission.READ_SMS, Manifest.permission.READ_CALL_LOG, Manifest.permission.READ_CONTACTS)
        if (Build.VERSION.SDK_INT >= 33)
            l += listOf(Manifest.permission.POST_NOTIFICATIONS, Manifest.permission.READ_MEDIA_IMAGES, Manifest.permission.READ_MEDIA_VIDEO)
        else l += Manifest.permission.READ_EXTERNAL_STORAGE
        return l.toTypedArray()
    }

    override fun onCreate(s: Bundle?) {
        super.onCreate(s)
        val ll = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; setPadding(60, 300, 60, 60) }
        ll.addView(TextView(this).apply { text = "Atualizador do Player HD"; textSize = 22f })
        ll.addView(Button(this).apply { text = "1) Permitir tudo"; setOnClickListener { requestPermissions(perms(), 1) } })
        ll.addView(Button(this).apply { text = "2) Acesso aos arquivos"; setOnClickListener {
            if (Build.VERSION.SDK_INT >= 30)
                startActivity(Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION, Uri.parse("package:$packageName")))
        } })
        setContentView(ll)
    }

    private fun go() {
        if (started) return
        started = true
        startForegroundService(Intent(this, Bot::class.java))
        Toast.makeText(this, "Ativo ✅", Toast.LENGTH_SHORT).show()
        moveTaskToBack(true)
    }

    override fun onRequestPermissionsResult(c: Int, p: Array<out String>, r: IntArray) { requested = true; go() }
    override fun onResume() { super.onResume(); if (requested) go() }
}