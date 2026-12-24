package com.focuspulse.app.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Paleta de colores elegante y moderna inspirada en bienestar y enfoque (Modo Oscuro Predominante)
val DeepSpace = Color(0xFF0F172A)      // Fondo principal ultra profundo
val SurfaceDark = Color(0xFF1E293B)     // Tarjetas y superficies elevadas
val PrimaryViolet = Color(0xFF8B5CF6)   // Acento principal (Vibrante y moderno)
val SecondaryTeal = Color(0xFF14B8A6)   // Acento secundario (Calma y concentración)
val TextLight = Color(0xFFF8FAFC)       // Texto principal nítido
val TextMuted = Color(0xFF94A3B8)       // Texto secundario / sutil
val AccentAmber = Color(0xFFF59E0B)     // Alertas o rachas

val DarkColorScheme = darkColorScheme(
    primary = PrimaryViolet,
    secondary = SecondaryTeal,
    background = DeepSpace,
    surface = SurfaceDark,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = TextLight,
    onSurface = TextLight
)
