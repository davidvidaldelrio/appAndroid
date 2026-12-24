# FocusPulse - Proyecto de Aplicación Android

## 📝 Descripción General
Aplicación de productividad y bienestar digital para Android que combina técnicas de concentración (Pomodoro, bloques de tiempo) con micro-asistencia de IA local y sonidos ambientales/binaurales. Diseñada para generar ingresos pasivos mediante un modelo Freemium + Anuncios no intrusivos + Suscripción Pro.

---

## ✅ Qué ya está HECHO (Estado Actual del Proyecto)

### Estructura del Proyecto
- Proyecto creado en: `/home/dvidald/Documentos/MIS DESARROLLOS/FocusPulse/`
- Configuración Gradle lista (`settings.gradle.kts`, `build.gradle.kts`)
- Wrapper de Gradle incluido (`gradlew`) para compilación desde terminal
- Estructura de carpetas estándar de Android (`app/src/main/java/`, `app/src/main/res/`)

### Arquitectura y UI (Interfaz de Usuario)
- **Paleta de colores personalizada:** "Deep Space" (oscuro, premium, relajante)
  - Fondo: `#0F172A` (DeepSpace)
  - Acento principal: `#8B5CF6` (Violet)
  - Acento secundario: `#14B8A6` (Teal)
- **MainActivity.kt:** Punto de entrada configurado con tema oscuro Material 3
- **MainScreen.kt:** Pantalla completa con:
  - Temporizador Pomodoro visual (círculo central con gradiente)
  - Modos: Enfoque (25min), Descanso Corto (5min), Descanso Largo (15min)
  - Controles: Play/Pause, Reinicio
  - selector de modos con animación de clip
  - Barra de navegación inferior con 3 pestañas:
    1. **Enfoque** (Timer) - Pantalla principal
    2. **Progreso** (Stats) - Estadísticas semanales
    3. **Premium** - Pantalla de suscripción stub
  - Widget de sonidos ambientales (interruptor simulado "Lluvia & Binaural")
  - Contador de sesiones completadas

### Tema y Recursos
- **Theme.kt:** Definición completa de `DarkColorScheme` con `FocusPulseTheme()` composable
- **Type.kt:** Función de tema que aplica la paleta a `MaterialTheme`
- **strings.xml:** Texto "FocusPulse"
- **themes.xml:** `Theme.FocusPulse` (hereda de `android:Theme.Material.NoActionBar`)
- **AndroidManifest.xml:** Permisos básicos (`WAKE_LOCK`, `POST_NOTIFICATIONS`)

### Lógica y Tests (Estructura Preparada)
- **app/build.gradle.kts:** Configurado con plugin Android 8.1.0 y Kotlin 1.9.0
- Dependencias de prueba incluidas:
  - `junit:junit:4.13.2` (tests unitarios)
  - `androidx.test.ext:junit:1.1.5` (tests de instrumentación)
  - `androidx.test.espresso:espresso-core:3.5.1` (tests de UI)
- Directorios creados para tests:
  - `app/src/test/java/com/focuspulse/app/` (tests unitarios)
  - `app/src/androidTest/java/com/focuspulse/app/` (tests de UI)
- Ejemplos de tests base creados:
  - `TimerUnitTest.kt` (esqueleto para lógica de temporizador)
  - `MainActivityTest.kt` (esqueleto para pruebas de actividad)

### Costes y Viabilidad
- **Inversión inicial:** $25 USD (Cuenta desarrollador Google Play) - **pendiente**
- **Costes operativos mensuales:** $0 USD (arquitectura Local-First, sin servidores)
- **Beneficio estimado:** 95-98% de los ingresos son netos (sin costes de servidor)

---

## 📋 Por Hacer (Roadmap Pendiente)

### Fase 1: Lógica del Temporizador (Alta Prioridad)
- [ ] Implementar lógica real de conteo regresivo en `MainScreen.kt`
- [ ] Gestionar transición entre modos (Enfoque → Descanso Corto → Descanso Largo)
- [ ] Guardar historial de sesiones en `Room Database` (SQLite local)
- [ ] Reiniciar/pausar correctamente al salir y volver a la app

### Fase 2: Integración de Monetización (Media Prioridad)
- [ ] Crear cuenta Google Play Console ($25 USD)
- [ ] Configurar **Google Play Billing Library** para suscripción Pro ($2.99/mes)
- [ ] Integrar **Google AdMob** para anuncios nativos
- [ ] Gestionar restauración de compras y estado Free vs Pro

### Fase 3: Funcionalidades IA y Enriquecimiento (Media Prioridad)
- [ ] Integrar API de Gemini (Google) para asistente de IA local/sugerencias
- [ ] Implementar selector real de paisajes sonoros (no solo interruptor simulado)
- [ ] Añadir gráficos estadísticos reales en la pantalla "Progreso"
- [ ] Implementar modo "Noche" y personalización de temas adicionales

### Fase 4: Tests y Calidad (Baja Prioridad Inicial)
- [ ] Escribir tests unitarios reales para la lógica del temporizador
- [ ] Crear pruebas de instrumento (Espresso) para la navegación
- [ ] Configurar lint rules y Proguard ofuscación avanzada

### Fase 5: Publicación (Siguiente paso crítico)
- [ ] Crear cuenta Google Play Console
- [ ] Preparar capturas de pantalla optimizadas (screenshots mockup)
- [ ] Redactar descripción de la ficha en la Play Store
- [ ] Firmar y subir el primer APK/AAB
- [ ] Monitorear primeras reseñas y métricas de retention

---

## 🛠️ Estado Técnico de los Archivos

| Archivo | Estado | Descripción |
| :--- | :--- | :--- |
| `settings.gradle.kts` | ✅ Listo | Configuración base del proyecto |
| `build.gradle.kts` (raíz) | ✅ Listo | Dependencies y plugin configuration |
| `app/build.gradle.kts` | ✅ Listo | Plugin Android 8.1.0 + Kotlin 1.9.0 |
| `AndroidManifest.xml` | ✅ Listo | Permisos mínimos obligatorios |
| `MainActivity.kt` | ✅ Listo | Punto de entrada con tema oscuro |
| `Theme.kt` / `Type.kt` | ✅ Listo | Paleta "DeepSpace" personalizada |
| `MainScreen.kt` | ✅ Listo | UI completa con temporizador y navegación |
| `strings.xml` / `themes.xml` | ✅ Listo | Recursos básicos |
| `app/src/test/` | ✅ Listo | Estructura lista para tests unitarios |
| `app/src/androidTest/` | ✅ Listo | Estructura lista para tests de UI |
| `proguard-rules.pro` | ✅ Listo | Rules ofuscación mínima |
| `gradlew` | ✅ Listo | Wrapper para compilación terminal |

---

## 💡 Próximos Pasos Recomendados

1.  **Compilar y probar localmente:**
    ```bash
    cd /home/dvidald/Documentos/MIS DESARROLLOS/FocusPulse
    ./gradlew assembleDebug
    # Probar con: ./gradlew installDebug (si tienes un dispositivo USB conectado)
    ```

2.  **Desarrollar lógica del temporizador:**
    Modificar `MainScreen.kt` para que el tiempo realmente cuente abajo y los modos funcionen.

3.  **Preparar publicación:**
    Crear cuenta Google Play Console y subir el APK generado.

4.  **Extender funcionalidades:**
    Añadir integración real de AdMob, Google Play Billing, y APIs de IA (Gemini).

---
*Generado el: 2026-12-21 a las 09:00 (hora local)*
*Ultima actualización de código: 2026-12-21 a las 10:44 (hora local)*