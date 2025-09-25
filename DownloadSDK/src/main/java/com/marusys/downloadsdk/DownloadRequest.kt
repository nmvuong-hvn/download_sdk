package com.marusys.downloadsdk

data class DownloadRequest(
    val url: String,
    val fileName: String,
    val downloadedBytes : Long = 0L,
)
