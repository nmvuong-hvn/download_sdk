package com.marusys.upgradefirmware

import android.os.Bundle
import android.os.Environment
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.marusys.upgradefirmware.ui.theme.DownloadingManager
import com.marusys.upgradefirmware.ui.theme.UpgradeFirmwareTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.File

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UpgradeFirmwareTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    val TAG = "Greeting"
    val context = LocalContext.current
    var dataLink by remember { mutableStateOf("") }
    val firmwareManager = remember { DownloadingManager.getInstance() }

    val scope = rememberCoroutineScope()
    var downloadId by remember {
        mutableLongStateOf(-1L)
    }
    LaunchedEffect(downloadId) {
        if (downloadId != -1L){
            firmwareManager.monitorDownloading()
        }
    }
    Scaffold (modifier = Modifier.fillMaxSize()){ paddingValues ->
        Column(modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)) {
            OutlinedTextField(dataLink, onValueChange = { dataLink = it }, modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp))
            Spacer(modifier = Modifier.height(30.dp))
            Row (modifier = Modifier.fillMaxSize(), horizontalArrangement = Arrangement.SpaceAround, verticalAlignment = Alignment.CenterVertically){
                Button(onClick = {
//                    val downloadRequest = DownloadRequest.Builder()
//                        .url(dataLink)
//                        .downloadId(1)
//                        .connectTimeOut(30_000)
//                        .build()
//                    try {
//                        downloadId = firmwareManager.startDownload(context,downloadRequest, downloadRequest.fileName, listener)
//                        println("Download started with ID: $downloadId")
//                    } catch (e: IllegalStateException) {
//                        println("Failed to start download: ${e.message}")
//                    }
                    downloadId = firmwareManager.downloadFile(dataLink)
                }) {
                    Text(text = "Started")
                }
            }
        }

    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    UpgradeFirmwareTheme {
        Greeting("Android")
    }
}