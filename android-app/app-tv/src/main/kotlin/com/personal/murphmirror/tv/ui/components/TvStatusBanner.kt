package com.personal.murphmirror.tv.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Info
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import com.personal.murphmirror.tv.ui.theme.TvColors
import com.personal.murphmirror.tv.ui.theme.TvDimens

@Composable
fun TvStatusBanner(
    message: String?,
    onDismiss: () -> Unit,
) {
    if (message == null) return

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = TvDimens.OverscanHorizontal, vertical = TvDimens.OverscanVertical),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(TvColors.Surface2)
                .border(1.dp, TvColors.FocusRing, RoundedCornerShape(12.dp))
                .clip(RoundedCornerShape(12.dp))
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = null,
                tint = TvColors.FocusRing,
                modifier = Modifier.size(20.dp),
            )
            Text(
                text = message,
                style = MaterialTheme.typography.bodyMedium,
                color = TvColors.TextPrimary,
                modifier = Modifier.weight(1f),
            )
            TvFocusableSurface(
                onClick = onDismiss,
                modifier = Modifier.size(32.dp),
                shape = CircleShape,
                backgroundColor = TvColors.Surface1,
                focusedBackgroundColor = TvColors.Surface3,
                role = Role.Button,
                contentDescription = "Dismiss",
            ) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = null,
                    tint = TvColors.TextSecondary,
                    modifier = Modifier.align(Alignment.Center).size(16.dp),
                )
            }
        }
    }
}
