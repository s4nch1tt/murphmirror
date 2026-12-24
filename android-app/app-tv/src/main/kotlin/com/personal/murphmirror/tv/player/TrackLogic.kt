package com.personal.murphmirror.tv.player

object TrackLogic {
    fun isCompleted(positionMs: Long, durationMs: Long): Boolean {
        return durationMs > 0 && positionMs >= durationMs * 0.9f
    }
}
