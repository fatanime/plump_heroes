package com.example.ui.components

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

private data class AmbientParticle(
    val xSeed: Float,
    val ySeed: Float,
    val speed: Float,
    val radius: Float,
    val driftAmp: Float,
    val phase: Float,
    val alpha: Float
)

/**
 * Animated live background with smooth Ken Burns breathing drift, subtle device-tilt parallax
 * (via accelerometer when available), and floating ambient dust/sparkle particles.
 */
@Composable
fun LiveParallaxBackground(
    imageRes: Int,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    imageAlpha: Float = 1.0f,
    particleColor: Color = Color(0xFFFFE599),
    particleCount: Int = 18,
    driftScale: Float = 1.12f,
    maxPanDp: Float = 18f,
    tiltEnabled: Boolean = true
) {
    val context = LocalContext.current

    // Ambient continuous motion so the background is visibly alive even without gyro/tilt sensors
    val infiniteTransition = rememberInfiniteTransition(label = "liveParallax")
    val driftPhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2.0 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 14000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "driftPhase"
    )
    val breathScale by infiniteTransition.animateFloat(
        initialValue = driftScale - 0.03f,
        targetValue = driftScale + 0.04f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 7500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "breathScale"
    )
    val particleTime by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 11000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "particleTime"
    )

    // Optional real-device accelerometer tilt parallax
    var tiltX by remember { mutableFloatStateOf(0f) }
    var tiltY by remember { mutableFloatStateOf(0f) }
    if (tiltEnabled) {
        DisposableEffect(context) {
            val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as? SensorManager
            val accel = sensorManager?.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
            val listener = object : SensorEventListener {
                override fun onSensorChanged(event: SensorEvent?) {
                    if (event == null || event.values.size < 2) return
                    val rawX = (event.values[0] / 9.8f).coerceIn(-1f, 1f)
                    val rawY = ((event.values[1] - 4.5f) / 9.8f).coerceIn(-1f, 1f)
                    // Smooth low-pass filter
                    tiltX = tiltX * 0.85f + rawX * 0.15f
                    tiltY = tiltY * 0.85f + rawY * 0.15f
                }

                override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
            }
            if (accel != null) {
                sensorManager.registerListener(listener, accel, SensorManager.SENSOR_DELAY_UI)
            }
            onDispose {
                if (accel != null) {
                    sensorManager.unregisterListener(listener)
                }
            }
        }
    }

    val particles = remember(particleCount) {
        List(particleCount) { idx ->
            val seed = (idx + 1) * 0.6180339f
            AmbientParticle(
                xSeed = ((seed * 3.7f) % 1f),
                ySeed = ((seed * 7.3f) % 1f),
                speed = 0.6f + ((idx * 17) % 10) * 0.08f,
                radius = 1.8f + (idx % 4) * 1.1f,
                driftAmp = 0.015f + (idx % 3) * 0.01f,
                phase = idx * 0.9f,
                alpha = 0.22f + (idx % 4) * 0.09f
            )
        }
    }

    Box(modifier = modifier.clipToBounds()) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxSize()
                .alpha(imageAlpha)
                .graphicsLayer {
                    val densityPx = density
                    val maxPanPx = maxPanDp * densityPx
                    val ambientX = sin(driftPhase.toDouble()).toFloat() * maxPanPx * 0.65f
                    val ambientY = cos((driftPhase * 0.7f).toDouble()).toFloat() * maxPanPx * 0.45f
                    val sensorX = -tiltX * maxPanPx * 0.75f
                    val sensorY = tiltY * maxPanPx * 0.55f
                    scaleX = breathScale
                    scaleY = breathScale
                    translationX = (ambientX + sensorX).coerceIn(-maxPanPx * 1.15f, maxPanPx * 1.15f)
                    translationY = (ambientY + sensorY).coerceIn(-maxPanPx * 0.95f, maxPanPx * 0.95f)
                }
        )

        if (particleCount > 0) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val w = size.width
                val h = size.height
                particles.forEach { p ->
                    val progress = (p.ySeed - particleTime * p.speed)
                    val wrappedY = ((progress % 1f) + 1f) % 1f
                    val swayX = sin((particleTime * 2f * PI.toFloat() + p.phase).toDouble()).toFloat() * p.driftAmp
                    val wrappedX = (((p.xSeed + swayX + tiltX * 0.02f) % 1f) + 1f) % 1f
                    val edgeFade = when {
                        wrappedY < 0.1f -> wrappedY / 0.1f
                        wrappedY > 0.9f -> (1f - wrappedY) / 0.1f
                        else -> 1f
                    }
                    drawCircle(
                        color = particleColor.copy(alpha = (p.alpha * edgeFade).coerceIn(0f, 1f)),
                        radius = p.radius * density,
                        center = Offset(wrappedX * w, wrappedY * h)
                    )
                }
            }
        }
    }
}
