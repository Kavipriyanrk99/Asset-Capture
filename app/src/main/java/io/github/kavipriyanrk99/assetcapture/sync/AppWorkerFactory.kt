package io.github.kavipriyanrk99.assetcapture.sync

import android.content.Context
import androidx.work.ListenableWorker
import androidx.work.WorkerFactory
import androidx.work.WorkerParameters
import io.github.kavipriyanrk99.assetcapture.di.AppContainer

class AppWorkerFactory(private val appContainer: AppContainer) : WorkerFactory() {
    override fun createWorker(
        appContext: Context,
        workerClassName: String,
        workerParameters: WorkerParameters
    ): ListenableWorker? {
        return when (workerClassName) {
            else -> null
        }
    }
}