package com.personal.murphmirror.tv

import android.app.SearchManager
import android.content.Intent
import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.ComponentActivity

/**
 * Invisible entry point for voice and link intents. It forwards the query to
 * [TvMainActivity] as a standard search and finishes immediately.
 *
 * - [MediaStore.INTENT_ACTION_MEDIA_PLAY_FROM_SEARCH]: "play <title>" requests
 * - [Intent.ACTION_VIEW]: links matched by the manifest filter
 */
class VoiceBridgeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val query = when (intent.action) {
            MediaStore.INTENT_ACTION_MEDIA_PLAY_FROM_SEARCH ->
                intent.getStringExtra(SearchManager.QUERY)
                    ?.takeIf { it.isNotBlank() }
                    ?.let { if (it.startsWith("play ", ignoreCase = true)) it else "play $it" }

            Intent.ACTION_VIEW -> intent.data?.toString()

            else -> null
        }

        if (!query.isNullOrBlank()) {
            val search = Intent(this, TvMainActivity::class.java)
                .setAction(Intent.ACTION_SEARCH)
                .putExtra(SearchManager.QUERY, query)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(search)
        }
        finish()
    }
}
