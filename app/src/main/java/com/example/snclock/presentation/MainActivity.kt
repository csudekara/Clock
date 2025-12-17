/* While this template provides a good starting point for using Wear Compose, you can always
 * take a look at https://github.com/android/wear-os-samples/tree/main/ComposeStarter to find the
 * most up to date changes to the libraries and their usages.
 */

package com.example.snclock.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text
import androidx.wear.compose.material.TimeText
import androidx.wear.tooling.preview.devices.WearDevices
import com.example.snclock.R
import com.example.snclock.presentation.theme.SnClockTheme
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.*
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Chip


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()

        super.onCreate(savedInstanceState)

        setTheme(android.R.style.Theme_DeviceDefault)

        setContent {
            WearApp("Android")
        }
    }
}

@Composable
fun WearApp(greetingName: String) {
    SnClockTheme {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colors.background),
            contentAlignment = Alignment.Center
        ) {
            HeartRateScreen()
        }
    }
}

@Composable
fun Greeting(greetingName: String) {
    Text(
        modifier = Modifier.fillMaxWidth(),
        textAlign = TextAlign.Center,
        color = MaterialTheme.colors.primary,
        text = stringResource(R.string.hello_world, greetingName)
    )
}

@Preview(device = WearDevices.SMALL_ROUND, showSystemUi = true)
@Composable
fun DefaultPreview() {
    WearApp("Preview Android")
}
@Composable
fun HeartRateRow(
    bpm: Int?,
    acceleration: Float,
    onMeasureClick: () -> Unit,
    onSendClick: () -> Unit
) {
//    Row(
//        modifier = Modifier
//            .fillMaxWidth()
//            .padding(horizontal = 8.dp),
//        verticalAlignment = Alignment.CenterVertically,
//        horizontalArrangement = Arrangement.SpaceBetween
//    ) {
//
//        Text(
//            text = bpm?.let { "$it BPM" } ?: "-- BPM",
//            color = MaterialTheme.colors.primary,
//            style = MaterialTheme.typography.title3
//        )
//
//        Chip(
//            label = { Text("Ölç") },
//            onClick = onMeasureClick
//        )
//
//        Chip(
//            label = { Text("Gönder") },
//            onClick = onSendClick
//        )
//    }
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = "${bpm ?: "--"} BPM | ${"%.2f".format(acceleration)} m/s²",
            style = MaterialTheme.typography.title3
        )

        Chip(
            label = { Text("Ölç") },
            onClick = onMeasureClick
        )

        Chip(
            label = { Text("Gönder") },
            onClick = onSendClick
        )
    }
}

@Composable
fun HeartRateScreen(
    viewModel: HeartRateViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) {
//    val bpm by viewModel.bpm.collectAsState()
//
//    HeartRateRow(
//        bpm = bpm,
//
//        onMeasureClick = {
//            viewModel.startMeasurement()
//        },
//
//        onSendClick = {
//            bpm?.let {
//                println("Gönderilen BPM: $it")
//            }
//        }
//    )
    val bpm by viewModel.bpm.collectAsState()
    val acceleration by viewModel.acceleration.collectAsState()

    HeartRateRow(
        bpm = bpm,
        acceleration = acceleration,
        onMeasureClick = { viewModel.startMeasurement() },
        onSendClick = {
            println("BPM=$bpm | İVME=$acceleration")
        }
    )
}
