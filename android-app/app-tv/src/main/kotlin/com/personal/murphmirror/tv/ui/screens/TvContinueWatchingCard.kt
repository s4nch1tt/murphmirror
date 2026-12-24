package com.personal.murphmirror.tv.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusProperties
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.personal.murphmirror.tv.data.api.Ott
import com.personal.murphmirror.tv.data.local.WatchHistoryEntry
import com.personal.murphmirror.tv.player.TrackLogic
import com.personal.murphmirror.tv.ui.components.TvActionButton
import com.personal.murphmirror.tv.ui.components.TvFocusableSurface
import com.personal.murphmirror.tv.ui.components.TvColors
import com.personal.murphmirror.tv.ui.components.TvDimens

@Composable
fun TvContinueWatchingCard(
    entry: WatchHistoryEntry,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    onLongClick: (() -> Unit)? = null,
    onFocused: (() -> Unit)? = null,
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val imageUrl = entry.backdrop.ifEmpty { entry.poster }
    val completed = TrackLogic.isCompleted(entry.positionMs, entry.durationMs)
    val progress = if (entry.durationMs > 0L && !completed) {
        (entry.positionMs.toFloat() / entry.durationMs.toFloat()).coerceIn(0f, 1f)
    } else {
        0f
    }
    val subLabel = when {
        entry.isSeries && completed && entry.nextContentId.isNotEmpty() ->
            "Up Next · S${entry.nextSeasonNum} E${entry.nextEpisodeNum}"
        entry.durationMs > 0L && !completed ->
            "${(entry.positionMs / 60000).toInt()}:${("%02d".format(entry.positionMs % 60000 / 1000))} left"
        completed -> "Watched"
        else -> if (entry.isSeries) "Series" else "Movie"
    }

    Column(
        modifier = modifier.width(TvDimens.OverscanHorizontal * 4),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        TvFocusableSurface(
            onClick = onClick,
            onLongClick = onLongClick,
            modifier = Modifier
                .width(TvDimens.OverscanHorizontal * 4)
                .height(TvDimens.OverscanHorizontal * 3),
            shape = RoundedCornerShape(10.dp),
            backgroundColor = TvColors.Surface1,
            focusedBackgroundColor = TvColors.Surface2,
            focusedBorderColor = TvColors.FocusRing,
            scaleOnFocus = 1.04f,
            role = Role.Button,
            contentDescription = "${entry.title}, ${entry.ott.displayName}, $subLabel",
            onFocused = onFocused,
        ) { focused ->
            androidx.compose.foundation.layout.Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(TvColors.Surface2)
                    .clip(RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center,
            ) {
                if (focused) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        tint = TvColors.TextPrimary,
                        modifier = Modifier.size(32.dp),
                    )
                }
                if (progress > 0f) {
                    androidx.compose.foundation.layout.Box(
                        modifier = Modifier
                            .align(androidx.compose.ui.Alignment.BottomStart)
                            .fillMaxWidth()
                            .height(3.dp)
                            .background(Color(0x44FFFFFF)),
                    ) {
                        androidx.compose.foundation.layout.Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer {
                                    transformOrigin = androidx.compose.ui.geometry.TransformOrigin(0f, 0.5f)
                                    scaleX = progress
                                }
                                .background(TvColors.Accent),
                        )
                    }
                }
            }
        }
        Text(
            text = entry.title,
            style = MaterialTheme.typography.labelLarge,
            color = TvColors.TextPrimary,
            maxLines = 1,
            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
        )
        Text(
            text = subLabel,
            style = MaterialTheme.typography.bodySmall,
            color = TvColors.TextSecondary,
            maxLines = 1,
            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
        )
    }
}

private fun TrackLogic.isCompleted(positionMs: Long, durationMs: Long): Boolean {
    return durationMs > 0 && positionMs >= durationMs * 0.9
}
