package com.marusys.downloadsdk

class DownloadTaskManager {

    private var currentState: DownloadingState = DownloadingState.None
    private var httpConnectionManager = HttpConnectionManager()

    suspend fun startDownloading(downloadRequest: DownloadRequest){
        currentState = DownloadingState.Connecting
        establishConnection(downloadRequest)
        currentState = DownloadingState.Downloading
        executingDownload()

    }

    private fun executingDownload() {
        httpConnectionManager.getInputStream()
    }

    private suspend fun establishConnection(downloadRequest: DownloadRequest) {
        httpConnectionManager.connect(downloadRequest)
    }
}


sealed class DownloadingState {
    data object None : DownloadingState()
    data object Connecting : DownloadingState()
    data object Downloading : DownloadingState()
    data class Disconnected(val message : String) : DownloadingState()
    data object Completed : DownloadingState()
    data object Failed : DownloadingState()
}