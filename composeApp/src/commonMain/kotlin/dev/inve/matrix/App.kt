package dev.inve.matrix

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview

import matrix.composeapp.generated.resources.Res
import matrix.composeapp.generated.resources.compose_multiplatform
import sdk.LogLevel
import sdk.TraceLogPacks
import sdk.TracingConfiguration
import sdk.TracingFileConfiguration

@Composable
@Preview
fun App() {
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        var matrixDemoText by remember { mutableStateOf("") }

        val tracingConfiguration = TracingConfiguration(
            logLevel = LogLevel.TRACE,
            traceLogPacks = TraceLogPacks.entries.toList(),
            extraTargets = listOf(""),
            writeToStdoutOrSystem = true,
            writeToFiles = TracingFileConfiguration(
                path = "logs",
                filePrefix = "matrix-logs",
                fileSuffix = ".log",
                maxFiles = 10u,
            ),
        )
        sdk.initPlatform(config = tracingConfiguration, useLightweightTokioRuntime = false)
        val clientBuilder = sdk.ClientBuilder().homeserverUrl("http://localhost:8008").sessionPaths(
            dataPath = "data",
            cachePath = "cache",
        )
        val scope = rememberCoroutineScope()
        var client: sdk.Client? by remember { mutableStateOf(null) }
        LaunchedEffect(Unit) {
            client = clientBuilder.build()
        }


        
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Button(onClick = { showContent = !showContent }) {
                Text("Click me!")
            }
            Button(
                onClick = {
                    scope.launch {
                        client?.login(username = "kushal", password = "kushalmahapatro", initialDeviceName = null, deviceId = null)
                    }
                }
            ) {
                Text("Test Matrix SDK")
            }
            
            if (matrixDemoText.isNotEmpty()) {
                Text("Matrix SDK Demo: $matrixDemoText", style = MaterialTheme.typography.bodyMedium)
            }
            
            AnimatedVisibility(showContent) {
                val greeting = remember { Greeting().greet() }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Image(painterResource(Res.drawable.compose_multiplatform), null)
                    Text("Compose: $greeting")
                }
            }
        }
    }
}