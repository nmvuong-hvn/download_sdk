package com.marusys.downloadsdk

import android.content.Context

class DownloadSDK (context: Context){

    interface DownloadState {
        fun onProgress(progress: Float)
        fun onChangedState(state : Int)
    }

    fun initialize(){

    }

    fun downloadFile(url: String, fileName: String){

    }
}