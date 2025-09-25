package com.marusys.downloadsdk

import android.annotation.SuppressLint
import java.net.HttpURLConnection
import java.net.URL

class HttpConnectionManager{
    private var connection : HttpURLConnection ?= null
    suspend fun connect(downloadRequest: DownloadRequest){
        connection = URL(downloadRequest.url).openConnection() as HttpURLConnection
        configureConnection(downloadRequest.downloadedBytes)
        connection?.connect()

    }

    @SuppressLint("DefaultLocale")
    fun configureConnection(downloadedBytes : Long){
        if (downloadedBytes > 0) {
            val rangeHeader = String.format(
                "bytes=%d-",
                downloadedBytes
            )
            connection?.addRequestProperty("Range", rangeHeader)
        }
    }

    fun getInputStream() = connection?.inputStream
    fun getResponseCode() = connection?.responseCode ?: 0
    fun getContentLength() = connection?.contentLengthLong ?: -1L

    fun close(){
        connection?.disconnect()
        connection = null
    }
}