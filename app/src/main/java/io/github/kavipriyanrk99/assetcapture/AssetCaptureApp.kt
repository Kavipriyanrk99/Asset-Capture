package io.github.kavipriyanrk99.assetcapture

import android.app.Application
import androidx.work.Configuration
import androidx.work.DelegatingWorkerFactory
import io.github.kavipriyanrk99.assetcapture.di.AppContainer
import io.github.kavipriyanrk99.assetcapture.sync.AppWorkerFactory

class AssetCaptureApp : Application(), Configuration.Provider {
    lateinit var appContainer: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        appContainer = AppContainer(this)
    }

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(appContainer.workerFactory)
            .build()
}