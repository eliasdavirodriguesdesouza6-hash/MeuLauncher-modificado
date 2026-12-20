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

package com.movtery.zalithlauncher.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * Tema "Nexus": visual futurista.
 * Fundo quase preto azulado, com ciano elétrico, violeta e magenta neon como destaques.
 */
internal val nexusDarkScheme: ColorScheme = darkColorScheme(
    primary = Color(0xFF00E5FF),
    onPrimary = Color(0xFF00363D),
    primaryContainer = Color(0xFF004F58),
    onPrimaryContainer = Color(0xFF9CF0FF),
    secondary = Color(0xFFB69DFF),
    onSecondary = Color(0xFF2A0B6E),
    secondaryContainer = Color(0xFF3F2A85),
    onSecondaryContainer = Color(0xFFE6DEFF),
    tertiary = Color(0xFFFF4DF0),
    onTertiary = Color(0xFF560050),
    tertiaryContainer = Color(0xFF7A0072),
    onTertiaryContainer = Color(0xFFFFD7F7),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF05070F),
    onBackground = Color(0xFFE6F1FF),
    surface = Color(0xFF080B16),
    onSurface = Color(0xFFE6F1FF),
    surfaceVariant = Color(0xFF1B2236),
    onSurfaceVariant = Color(0xFFA9B8D4),
    outline = Color(0xFF5D6F94),
    outlineVariant = Color(0xFF263250),
    scrim = Color(0xFF000000),
    inverseSurface = Color(0xFFE6F1FF),
    inverseOnSurface = Color(0xFF0B1020),
    inversePrimary = Color(0xFF006874),
    surfaceDim = Color(0xFF05070F),
    surfaceBright = Color(0xFF1F2842),
    surfaceContainerLowest = Color(0xFF03050B),
    surfaceContainerLow = Color(0xFF0A0E1B),
    surfaceContainer = Color(0xFF0E1324),
    surfaceContainerHigh = Color(0xFF151C33),
    surfaceContainerHighest = Color(0xFF1C2540),
)

internal val nexusLightScheme: ColorScheme = lightColorScheme(
    primary = Color(0xFF006874),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFF9CF0FF),
    onPrimaryContainer = Color(0xFF001F24),
    secondary = Color(0xFF5B3FC4),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFE6DEFF),
    onSecondaryContainer = Color(0xFF1B0059),
    tertiary = Color(0xFFA2009A),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFFFD7F7),
    onTertiaryContainer = Color(0xFF38003A),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF410002),
    background = Color(0xFFF4F9FF),
    onBackground = Color(0xFF0B1020),
    surface = Color(0xFFF4F9FF),
    onSurface = Color(0xFF0B1020),
    surfaceVariant = Color(0xFFDCE6F5),
    onSurfaceVariant = Color(0xFF414C63),
    outline = Color(0xFF6F7B94),
    outlineVariant = Color(0xFFC0CBE0),
    scrim = Color(0xFF000000),
    inverseSurface = Color(0xFF1F2842),
    inverseOnSurface = Color(0xFFE6F1FF),
    inversePrimary = Color(0xFF00E5FF),
    surfaceDim = Color(0xFFD5DEEC),
    surfaceBright = Color(0xFFF4F9FF),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFEDF3FC),
    surfaceContainer = Color(0xFFE6EEF9),
    surfaceContainerHigh = Color(0xFFDFE8F5),
    surfaceContainerHighest = Color(0xFFD8E2F0),
)
