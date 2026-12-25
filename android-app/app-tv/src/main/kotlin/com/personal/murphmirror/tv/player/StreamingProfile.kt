package com.personal.murphmirror.tv.player

import android.content.Context

enum class StreamingProfile(
    val displayName: String,
    val minBufferMs: Int,
    val maxBufferMs: Int,
    val targetBufferBytes: Int,
) {
    TvLowRam("Low RAM TV", 2000, 5000, 24 * 1024 * 1024),
    TvStandard("Standard TV", 3000, 8000, 44 * 1024 * 1024);

    companion object {
        fun forTv(context: Context): StreamingProfile {
            // Simple heuristic - in production check RAM
            return TvStandard
        }
    }
}
