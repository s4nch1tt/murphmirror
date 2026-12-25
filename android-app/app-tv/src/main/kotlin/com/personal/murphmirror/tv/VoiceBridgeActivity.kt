package com.personal.murphmirror.tv

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.personal.murphmirror.tv.ui.theme.TvColors

/**
 * Amazon SYTV (Smart YouTube TV) Voice Bridge.
 *
 * Handles voice search intents from Fire TV Alexa remote:
 * - android.media.action.MEDIA_PLAY_FROM_SEARCH - voice search with query
 * - android.intent.action.VIEW - deep links from YouTube/NetMirror
 *
 * Routes voice commands through MurphMirror's existing search/play pipeline
 * so "play weak hero in netmirror" works natively instead of opening App Store.
 */
class VoiceBridgeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val intent = intent
        val action = intent.action

        when (action) {
            "android.media.action.MEDIA_PLAY_FROM_SEARCH" -> {
                val query = intent.getStringExtra("android.media.extra.SEARCH_QUERY") ?: ""
                val intent = Intent(this, TvMainActivity::class.java).apply {
                    action = "android.intent.action.SEARCH"
                    putExtra("android.app.extra.QUERY", query)
                    addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                startActivity(intent)
                finish()
            }

            "android.intent.action.VIEW" -> {
                val data = intent.data
                if (data != null) {
                    val query = data.toString()
                    val intent = Intent(this, TvMainActivity::class.java).apply {
                        action = "android.intent.action.SEARCH"
                        putExtra("android.app.extra.QUERY", query)
                        addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                    startActivity(intent)
                }
                finish()
            }

            else -> {
                finish()
            }
        }
    }

    @Composable
    fun VoiceBridgeContent() {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = TvColors.Canvas
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Voice Bridge",
                    style = MaterialTheme.typography.headlineMedium,
                    color = TvColors.TextPrimary
                )
            }
        }
    }
}

@Composable
fun VoiceBridgeContent() = VoiceBridgeActivity().VoiceBridgeContent()
