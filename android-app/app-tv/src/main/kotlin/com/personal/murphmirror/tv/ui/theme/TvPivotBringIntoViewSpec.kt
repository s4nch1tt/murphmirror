package com.personal.murphmirror.tv.ui.theme

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.gestures.BringIntoViewSpec
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalFoundationApi::class)
object TvPivotBringIntoViewSpec : BringIntoViewSpec {
    override fun calculateScrollDistance(offset: Float, size: Float, containerSize: Float): Float {
        if (containerSize <= 0f || size <= 0f) return 0f
        val trailingEdge = offset + size
        val pivotLeading = (containerSize * 0.14f).coerceAtMost((containerSize - size).coerceAtLeast(0f))
        val safeTrailing = containerSize - (containerSize * 0.08f)
        return when {
            size >= containerSize -> offset
            offset >= pivotLeading && trailingEdge <= safeTrailing -> 0f
            offset < pivotLeading -> offset - pivotLeading
            else -> {
                val delta = trailingEdge - safeTrailing
                if (kotlin.math.abs(delta) < 1f) 0f else delta
            }
        }
    }
}
