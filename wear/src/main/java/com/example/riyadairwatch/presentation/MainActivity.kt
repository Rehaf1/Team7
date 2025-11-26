package com.example.riyadairwatch.presentation

import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.delay

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.wear.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.rotate

//import androidx.wear.compose.material.CardDefaults
//import androidx.wear.compose.material.CardDefaults
import androidx.wear.compose.material3.Card
import androidx.wear.compose.material3.CardDefaults
//import androidx.wear.compose.material.Card
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.getValue
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.gestures.detectDragGestures
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
//import androidx.wear.compose.material.CardDefaults

import androidx.compose.ui.graphics.SolidColor
import androidx.wear.compose.material.Button
import androidx.wear.compose.material.ButtonColors
import androidx.wear.compose.material.Icon
//import androidx.compose.material.IconButton
//import androidx.wear.compose.material3.CardDefaults

import com.example.riyadairwatch.presentation.theme.RiyadhAirGradient
import com.example.riyadairwatch.presentation.theme.RiyadhAirPurple
import com.example.riyadairwatch.presentation.theme.RiyadhAirPurpleLight
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState

import androidx.compose.runtime.produceState
import kotlinx.coroutines.delay
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
// Compose core
import androidx.compose.runtime.*

// Layout
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.Image
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.text.style.TextAlign

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border

// UI

import androidx.wear.compose.material.Text

//import androidx.wear.compose.material.Card
import androidx.wear.compose.material.ButtonDefaults
// Drawing
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.text.font.FontWeight

// Theme
import com.example.riyadairwatch.presentation.theme.*

import androidx.compose.foundation.background
import com.example.riyadairwatch.presentation.theme.RiyadAirWatchTheme


import androidx.wear.compose.material.SwipeToDismissBox
import androidx.wear.compose.material.rememberSwipeToDismissBoxState

import com.example.riyadairwatch.R

fun createNotificationChannel(context: Context) {
    val channelId = "gate_updates"
    val channelName = "Gate / Journey Updates"
    val importance = NotificationManager.IMPORTANCE_HIGH

    val channel = NotificationChannel(channelId, channelName, importance)
    val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    manager.createNotificationChannel(channel)
}
fun updateJourneyProgress(context: Context) {
    val steps = listOf(10, 20, 40, 60, 80, 100)

    CoroutineScope(Dispatchers.Default).launch {
        for (p in steps) {

            val builder = NotificationCompat.Builder(context, "gate_updates")
                .setSmallIcon(R.drawable.plane)
                .setContentTitle("Journey Progress")
                .setContentText("Progress: 50%")
                .setOngoing(true)
                .setOnlyAlertOnce(true)
                .setProgress(100, p, false)
                .setStyle(
                    NotificationCompat.BigTextStyle().bigText(
                        """
                        Journey Progress: 50%
                        
                        Home---•---•--•--Takeoff
                        """.trimIndent()
                    )
                )
                .setColor(android.graphics.Color.parseColor("#5B2A86"))


            NotificationManagerCompat.from(context).notify(101, builder.build())

            delay(3000)
        }
    }
}


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 1)
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            requestPermissions(arrayOf(android.Manifest.permission.VIBRATE), 2)
        }
        createNotificationChannel(this)
        updateJourneyProgress(this)


        setContent{
             RiyadAirWatchTheme{

                var currentScreen by remember { mutableStateOf("home") }

                 when (currentScreen) {
                     "home" -> HomeScreen(
                         onOpenBoarding = { currentScreen = "boarding" },
                         onOpenRoute = { currentScreen = "route" },
                         onOpenSteps = { currentScreen = "steps" }
                     )

                     "boarding" -> BoardingPassScreen(
                         onBack = { currentScreen = "home" }
                     )

                     "route" -> AutoNavigationScreen(
                         onBack = { currentScreen = "home" }
                     )

                     "steps" -> FlightRouteScreen(
                         onBack = { currentScreen = "home" }
                     )
                 }
            }

        }
    }
}

@Composable
fun HomeScreen(
    onOpenBoarding: () -> Unit,
    onOpenRoute: () -> Unit,
    onOpenSteps: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(RiyadhAirGradient)
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    val (dx, dy) = dragAmount
                    if (dx > 50) onOpenBoarding()
                    if (dx < -50) onOpenRoute()
                    if (dy > 50) onOpenSteps()
                }
            }
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Image(
                painter = painterResource(id = R.drawable.logo_riyadh),
                contentDescription = null,
                modifier = Modifier.size(32.dp)
            )

            Spacer(Modifier.height(5.dp))

            Text("BOARDING IN", color = Color.White, fontSize = 12.sp)
            BoardingCountdownText()
            Spacer(Modifier.height(8.dp))

            Text("RUH → JFK", color = Color.White, fontSize = 14.sp)
            Text("Flight RX 125 · Gate D42", color = Color.LightGray, fontSize = 10.sp)

            Spacer(Modifier.height(8.dp))

            Text(
                "← Swipe →",
                color = Color.White.copy(alpha = 0.6f),
                fontSize = 10.sp
            )
        }
    }
}
@Composable
fun BoardingCountdownText() {
    val context = LocalContext.current
    val vibrator = context.getSystemService(Vibrator::class.java)

    val targetTimeMillis = remember {
        System.currentTimeMillis() + (25 * 60 * 1000) // 25 min
    }

    var timeLeft by remember { mutableStateOf(targetTimeMillis - System.currentTimeMillis()) }

    LaunchedEffect(Unit) {
        while (true) {
            timeLeft = targetTimeMillis - System.currentTimeMillis()
            delay(1000)

            // Trigger haptic + notification at 20 min left
            if (timeLeft in (20 * 60 * 1000 - 1000)..(20 * 60 * 1000 + 1000)) {
                showBoardingAlert(context)
                vibrator.vibrate(VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE))
            }
        }
    }

    val totalSeconds = (timeLeft / 1000).coerceAtLeast(0)
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60

    Text(
        text = String.format("%02d:%02d", minutes, seconds),
        color = Color(0xFFFFB5A0),
        fontSize = 32.sp
    )
}



@Composable
fun HomeButton(label: String, action: () -> Unit) {
    Box(
        modifier = Modifier
            .width(70.dp)
            .height(36.dp)
            .border(
                width = 1.dp,
                color = Color.White.copy(alpha = 0.5f),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(2.dp)
    ) {
        androidx.wear.compose.material.Button(
            onClick = action,
            colors = ButtonDefaults.buttonColors(
                backgroundColor = Color(0x332C0654) // faint purple background
            ),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            Text(
                text = label,
                fontSize = 11.sp,
                color = Color.White
            )
        }
    }
}

@Composable
fun BoardingPassScreen(onBack: () -> Unit) {
    SwipeToDismissBox(
        onDismissed = { onBack() }
    ) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(RiyadhAirGradient)
                .padding(10.dp)
                .pointerInput(Unit) {
                    detectHorizontalDragGestures { _, dragAmount ->
                        if (dragAmount > 40) onBack()
                    }
                }
        ) {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),     // ✅ MAKE SCREEN SCROLLABLE
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                // 🔙 Top bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        onClick = onBack,
                        colors = ButtonDefaults.buttonColors(backgroundColor = Color.Transparent),
                        modifier = Modifier.size(32.dp),
                        shape = CircleShape
                    ) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_back),
                            contentDescription = "Back",
                            tint = Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = R.drawable.logo_riyadh),
                            contentDescription = null,
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("BOARDING PASS", color = Color.White, fontSize = 12.sp)
                    }

                    Spacer(modifier = Modifier.width(25.dp))
                }

                Spacer(modifier = Modifier.height(10.dp))


                // ✨ CARD — stretch + scroll content inside
                Card(
                    onClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()   // ✅ CARD adapts to content (not fixed!)
                        .padding(horizontal = 6.dp),
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White)
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        // ✈️ RUH ↔ JFK
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("RIYADH", fontSize = 10.sp, color = Color.Gray)
                                Text(
                                    "RUH",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.DarkGray
                                )
                            }

                            Icon(
                                painter = painterResource(id = R.drawable.plane),
                                contentDescription = null,
                                tint = RiyadhAirPurple,
                                modifier = Modifier.size(22.dp)
                            )

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("NEW YORK", fontSize = 10.sp, color = Color.Gray)
                                Text(
                                    "JFK",
                                    fontSize = 20.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color.DarkGray
                                )
                            }
                        }

                        Spacer(Modifier.height(16.dp))

                        // Passenger + Class + Seat
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text("NAME", fontSize = 9.sp, color = Color.Gray)
                                Text("SAAD AlFAlEH", fontSize = 12.sp, color = Color.DarkGray)
                            }

                            Column(horizontalAlignment = Alignment.End) {
                                Text("CLASS", fontSize = 9.sp, color = Color.Gray)
                                Text("B", fontSize = 12.sp, color = Color.DarkGray)
                            }
                        }

                        // QR code
                        QRPreview()

                        Spacer(modifier = Modifier.height(12.dp))

                        // Boarding time
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("BOARDING TIME", fontSize = 9.sp, color = Color.Gray)
                            Text("14:30", fontSize = 15.sp, color = RiyadhAirPurple)
                        }
                    }
                }

                Spacer(Modifier.height(20.dp))
            }
        }
    }
}
@Composable
fun AutoNavigationScreen(onBack: () -> Unit) {

    val steps = listOf(
        "Turn left past the seating area",
        "Forward through the Duty-Free zone",
        "Pass Starbucks on your right",
        "Follow the signs for Gates D10–D16",
        "Gate D14 will be on your left"
    )
    val directions = listOf(
        "left",   // Straight past seating
        "forward",   // Duty free
        "right",     // Starbucks on your right
        "forward",   // Follow signs
        "left"       // Gate on your left
    )

    val stepDuration = 5000L   // 3 sec demo
    var currentStep by remember { mutableStateOf(0) }
    var progress by remember { mutableStateOf(1f) }

    // Animate progress each step
    LaunchedEffect(currentStep) {
        progress = 1f
        val interval = 30L
        val count = (stepDuration / interval).toInt()
        repeat(count) {
            progress -= 1f / count
            delay(interval)
        }
        if (currentStep < steps.lastIndex) currentStep++
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(RiyadhAirGradient)
            .pointerInput(Unit) {
                detectHorizontalDragGestures { _, drag ->
                    if (drag > 40) onBack()
                }
            }
            .padding(14.dp)
    ) {

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            val arrowRotation = when (directions[currentStep]) {
                "left" -> 180f      // ←
                "right" -> 0f       // →
                "forward" -> 270f   // ↑
                else -> 0f
            }
            Spacer(Modifier.height(8.dp))

            // Title only (no Step X/5)
            Text(
                text = "To Gate D14",
                color = Color.White,
                fontSize = 18.sp

            )

            Spacer(Modifier.height(15.dp))   // ⭐ moves card upward

            // ⭐ The card you like
            Card(
                onClick = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp),
                shape = RoundedCornerShape(28.dp),
                backgroundPainter = androidx.wear.compose.material.CardDefaults.cardBackgroundPainter(
                    startBackgroundColor = Color.White.copy(alpha = 0.20f),
                    endBackgroundColor = Color.White.copy(alpha = 0.10f)
                ),
                contentColor = Color.White
            ) {

                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    // ← Arrow on the left
                    Icon(
                        painter = painterResource(id = R.drawable.next),
                        contentDescription = null,
                        tint = RiyadhAirPurple,
                        modifier = Modifier
                            .size(42.dp)
                            .rotate(arrowRotation)

                    )

                    Spacer(Modifier.width(16.dp))

                    // Text on the right
                    Text(
                        text = steps[currentStep],
                        color = Color.White,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // ⭐ Time Left
            Text(
                text = "${(progress * 5).toInt()}m left",   // 5 = stepDuration in seconds
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 13.sp
            )
        }

        // Back Button
        Button(
            onClick = onBack,
            colors = ButtonDefaults.buttonColors(backgroundColor = Color.Transparent),
            shape = CircleShape,
            modifier = Modifier
                .align(Alignment.TopStart)
                .size(36.dp)
                .padding(4.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_back),
                contentDescription = "Back",
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}




@Composable
fun FlightRouteScreen(onBack: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(RiyadhAirGradient)
    ) {
        Text("Flight Route", color = Color.White)

        Button(onClick = onBack, modifier = Modifier.align(Alignment.BottomCenter)) {
            Text("Back")
        }
    }
}
@Composable
fun QRPreview() {
    Canvas(
        modifier = Modifier
            .size(180.dp)                 // 🔥 Bigger QR area
            .border(3.dp, Color.LightGray, RoundedCornerShape(20.dp))
            .padding(12.dp)
    ) {

        // --- SCALE FACTOR (old size was ~90dp → new is 180dp) ---
        val S = 2f   // multiply everything by 2

        // Large 3 markers (top-left, top-right, bottom-left)
        drawRect(Color.Black, topLeft = Offset(10f * S, 10f * S), size = Size(20f * S, 20f * S))
        drawRect(Color.Black, topLeft = Offset(70f * S, 10f * S), size = Size(20f * S, 20f * S))
        drawRect(Color.Black, topLeft = Offset(10f * S, 70f * S), size = Size(20f * S, 20f * S))

        // Center square
        drawRect(Color.Black, topLeft = Offset(40f * S, 40f * S), size = Size(20f * S, 20f * S))

        // Small squares (scaled)
        drawRect(Color.Black, topLeft = Offset(50f * S, 20f * S), size = Size(8f * S, 8f * S))
        drawRect(Color.Black, topLeft = Offset(30f * S, 50f * S), size = Size(8f * S, 8f * S))
        drawRect(Color.Black, topLeft = Offset(60f * S, 60f * S), size = Size(8f * S, 8f * S))
        drawRect(Color.Black, topLeft = Offset(20f * S, 40f * S), size = Size(8f * S, 8f * S))
        drawRect(Color.Black, topLeft = Offset(70f * S, 50f * S), size = Size(8f * S, 8f * S))
    }

}

fun showBoardingAlert(context: Context) {
    val channelId = "boarding_channel"

    // Create notification channel (required for Android 8+)
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        val channel = NotificationChannel(
            channelId,
            "Boarding Alerts",
            NotificationManager.IMPORTANCE_HIGH
        )
        val manager = context.getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(channel)
    }

    // Notification layout
    val notification = NotificationCompat.Builder(context, channelId)
        .setSmallIcon(R.drawable.logo_riyadh)
        .setContentTitle("Boarding Soon")
        .setContentText("20 minutes left until boarding.")
        .setPriority(NotificationCompat.PRIORITY_HIGH)
        .setVibrate(longArrayOf(0, 400, 200, 400))
        .build()

    NotificationManagerCompat.from(context).notify(1001, notification)
}



