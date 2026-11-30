package com.mobilenext.playground

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar

// Opened by https links to the two test hosts in the manifest. The hosts have no
// assetlinks.json, so Android never verifies them; a test approves them with
// `pm set-app-links` (Android 12+) and reads the URL back from the screen.
class AppLinkActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_app_link)

        setSupportActionBar(findViewById<MaterialToolbar>(R.id.toolbar))
        supportActionBar?.title = "App Link"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        findViewById<TextView>(R.id.url).text = intent.dataString ?: "(none)"
    }
}
