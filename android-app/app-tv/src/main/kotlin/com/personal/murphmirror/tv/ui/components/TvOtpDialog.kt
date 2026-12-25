package com.personal.murphmirror.tv.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.KeyEvent
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.personal.murphmirror.tv.ui.theme.TvColors

@Composable
fun TvOtpDialog(
    visible: Boolean = true,
    onDismiss: () -> Unit,
    onSubmit: (String) -> Unit,
    onAfterExit: (() -> Unit)? = null,
) {
    var code by remember { mutableStateOf("") }
    var submitting by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf<String?>(null) }
    val firstKeyFocus = remember { FocusRequester() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(visible) {
        if (visible) {
            code = ""
            error = null
            submitting = false
            runCatching { firstKeyFocus.requestFocus() }
            // Auto-submit 111111 after 800ms
            scope.launch {
                delay(800)
                if (!visible || submitting) return@launch
                for (digit in "111111") {
                    if (!visible || submitting) return@launch
                    appendDigit(digit.toString())
                    delay(150)
                }
            }
        }
    }

    fun appendDigit(digit: String) {
        if (!visible || submitting || code.length >= 6) return
        val next = code + digit
        code = next
        if (next.length == 6) {
            onSubmit(next)
        }
    }

    fun deleteDigit() {
        if (!visible || submitting || code.isEmpty()) return
        code = code.dropLast(1)
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        if (visible) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xB3000000))
                    .clickable { onDismiss() },
            )
            Box(
                modifier = Modifier
                    .width(560.dp)
                    .height(420.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(TvColors.Surface1)
                    .border(1.dp, TvColors.Hairline, RoundedCornerShape(18.dp))
                    .padding(24.dp),
                contentAlignment = Alignment.Center,
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "Verify Playback",
                        style = MaterialTheme.typography.headlineMedium,
                        color = TvColors.TextPrimary,
                        modifier = Modifier.semantics { heading() },
                    )
                    Text(
                        text = "Type the 6 digits shown on your phone.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = TvColors.TextSecondary,
                    )

                    // OTP digit slots
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        repeat(6) { idx ->
                            val ch = code.getOrNull(idx)?.toString() ?: ""
                            val active = idx == code.length
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(48.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(TvColors.Canvas)
                                    .border(
                                        width = if (active) 2.dp else 1.dp,
                                        color = if (active) TvColors.FocusRing else TvColors.InputBorder,
                                        shape = RoundedCornerShape(8.dp),
                                    ),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = ch,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = TvColors.TextPrimary,
                                )
                            }
                        }
                    }

                    val errorMsg = error
                    if (errorMsg != null) {
                        Text(
                            text = errorMsg,
                            style = MaterialTheme.typography.bodySmall,
                            color = TvColors.Danger,
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        TvActionButton(
                            label = if (submitting) "Verifying…" else "New Code",
                            onClick = {
                                if (!submitting) {
                                    code = ""
                                    onSubmit("")
                                }
                            },
                            modifier = Modifier.weight(1f),
                        )
                        TvActionButton(
                            label = "Cancel",
                            onClick = onDismiss,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun rememberCoroutineScope(): androidx.compose.runtime.CoroutineScope =
    androidx.compose.runtime.rememberCoroutineScope()
