/*
 * Zalith Launcher 2
 * Copyright (C) 2025-2026 MovTery <movtery228@qq.com> and contributors
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/gpl-3.0.txt>.
 */

package com.movtery.zalithlauncher.ui.screens.game.elements

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringArrayResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.movtery.zalithlauncher.R
import kotlinx.coroutines.delay

/**
 * Cartão de carregamento futurista, mostrado enquanto o jogo abre.
 * Anéis neon girando, barra de energia animada e dicas que trocam sozinhas.
 */
@Composable
fun NexusLoadingCard(
    versionName: String,
    versionInfo: String?,
    rendererName: String?,
    rendererIsPlugin: Boolean,
    onClose: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val primary = colors.primary
    val secondary = colors.secondary
    val tertiary = colors.tertiary
    val track = colors.outlineVariant
    val shape = RoundedCornerShape(24.dp)

    val transition = rememberInfiniteTransition(label = "nexus_loading")
    val spinA by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(2400, easing = LinearEasing)),
        label = "spinA"
    )
    val spinB by transition.animateFloat(
        initialValue = 360f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(tween(3600, easing = LinearEasing)),
        label = "spinB"
    )
    val spinC by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(1500, easing = LinearEasing)),
        label = "spinC"
    )
    val pulse by transition.animateFloat(
        initialValue = 0.55f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )
    val sweep by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(1800, easing = LinearEasing)),
        label = "sweep"
    )

    val tips = stringArrayResource(R.array.nexus_loading_tips)
    var tipIndex by remember { mutableIntStateOf(0) }
    LaunchedEffect(tips.size) {
        if (tips.size > 1) {
            while (true) {
                delay(3500)
                tipIndex = (tipIndex + 1) % tips.size
            }
        }
    }

    Column(
        modifier = modifier
            .clip(shape)
            .background(
                Brush.verticalGradient(
                    listOf(
                        colors.surfaceContainerLow.copy(alpha = 0.96f),
                        colors.surfaceContainerLowest.copy(alpha = 0.96f)
                    )
                )
            )
            .border(
                border = BorderStroke(
                    width = 1.2.dp,
                    brush = Brush.linearGradient(
                        listOf(primary.copy(alpha = pulse), tertiary.copy(alpha = pulse))
                    )
                ),
                shape = shape
            )
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Anéis giratórios com núcleo pulsante
            Canvas(modifier = Modifier.size(76.dp)) {
                val stroke = 4.dp.toPx()
                fun ring(inset: Float, start: Float, sweepAngle: Float, color: Color) {
                    val ringSize = Size(size.width - inset * 2, size.height - inset * 2)
                    val topLeft = Offset(inset, inset)
                    drawArc(
                        color = color.copy(alpha = 0.14f),
                        startAngle = 0f,
                        sweepAngle = 360f,
                        useCenter = false,
                        topLeft = topLeft,
                        size = ringSize,
                        style = Stroke(width = stroke)
                    )
                    drawArc(
                        color = color,
                        startAngle = start,
                        sweepAngle = sweepAngle,
                        useCenter = false,
                        topLeft = topLeft,
                        size = ringSize,
                        style = Stroke(width = stroke, cap = StrokeCap.Round)
                    )
                }
                ring(stroke / 2f, spinA, 110f, primary)
                ring(stroke * 2.4f, spinB, 150f, secondary)
                ring(stroke * 4.3f, spinC, 80f, tertiary)

                val center = size.width / 2f
                val half = size.width * 0.1f * (0.7f + pulse * 0.5f)
                drawRoundRect(
                    color = primary.copy(alpha = pulse),
                    topLeft = Offset(center - half, center - half),
                    size = Size(half * 2f, half * 2f),
                    cornerRadius = CornerRadius(half * 0.35f)
                )
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = "LÁPIS",
                    color = primary,
                    fontWeight = FontWeight.Black,
                    letterSpacing = 4.sp,
                    style = MaterialTheme.typography.labelLarge
                )
                Text(
                    text = stringResource(R.string.game_loading),
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    modifier = Modifier.alpha(0.8f),
                    text = stringResource(R.string.game_loading_version_name, versionName),
                    style = MaterialTheme.typography.labelLarge
                )
                versionInfo?.let { info ->
                    Text(
                        modifier = Modifier.alpha(0.8f),
                        text = stringResource(R.string.game_loading_version_info, info),
                        style = MaterialTheme.typography.labelLarge,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                rendererName?.let { name ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            modifier = Modifier.alpha(0.8f),
                            text = stringResource(R.string.game_loading_renderer, name),
                            style = MaterialTheme.typography.labelLarge
                        )
                        if (rendererIsPlugin) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(colors.primaryContainer)
                                    .padding(horizontal = 6.dp, vertical = 1.dp)
                            ) {
                                Text(
                                    text = stringResource(R.string.generic_plugin),
                                    color = colors.onPrimaryContainer,
                                    style = MaterialTheme.typography.labelSmall
                                )
                            }
                        }
                    }
                }
            }

            IconButton(onClick = onClose) {
                Icon(
                    modifier = Modifier.size(18.dp),
                    painter = painterResource(R.drawable.ic_close),
                    contentDescription = stringResource(R.string.generic_close)
                )
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Barra de energia: um feixe de luz que corre da esquerda para a direita
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(3.dp))
        ) {
            drawRect(color = track)
            val segment = size.width * 0.4f
            val x = sweep * (size.width + segment) - segment
            drawRect(
                brush = Brush.horizontalGradient(
                    colors = listOf(Color.Transparent, primary, tertiary, Color.Transparent),
                    startX = x,
                    endX = x + segment
                )
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Dicas que trocam sozinhas
        Crossfade(
            targetState = tipIndex,
            animationSpec = tween(500),
            label = "nexus_tip"
        ) { index ->
            Text(
                modifier = Modifier.alpha(0.75f),
                text = tips.getOrElse(index) { "" },
                style = MaterialTheme.typography.labelMedium,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
