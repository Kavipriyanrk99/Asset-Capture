package io.github.kavipriyanrk99.assetcapture.di

import android.content.Context
import androidx.browser.trusted.TokenStore
import androidx.work.DelegatingWorkerFactory
import io.github.kavipriyanrk99.assetcapture.BuildConfig
import io.github.kavipriyanrk99.assetcapture.core.network.AuthInterceptor
import io.github.kavipriyanrk99.assetcapture.data.local.AssetCaptureDatabase
import io.github.kavipriyanrk99.assetcapture.data.network.FEIBApiService
import io.github.kavipriyanrk99.assetcapture.sync.AppWorkerFactory
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlin.time.Duration.Companion.seconds

class AppContainer(appContext: Context) {
    val appScope by lazy { CoroutineScope(SupervisorJob() + Dispatchers.Default) }

    val json = Json {
        ignoreUnknownKeys = true
        explicitNulls = false
        encodeDefaults = true
    }

    val jsonMediaType = "application/json".toMediaType()

    val assetCaptureDatabase by lazy {
        AssetCaptureDatabase.getInstance(appContext)
    }

    private val baseHttp by lazy {
        OkHttpClient.Builder()
            .connectTimeout(15.seconds)
            .readTimeout(60.seconds)
            .apply {
                if(BuildConfig.DEBUG) {
                    val httpLoggingInterceptor = HttpLoggingInterceptor().apply {
                        level = HttpLoggingInterceptor.Level.BASIC
                        redactHeader(AuthInterceptor.AUTH_HEADER)
                    }
                }
            }
            .build()
    }

    val feIbHttp by lazy {
        baseHttp
            .newBuilder()
            .addInterceptor(AuthInterceptor(null))
            .build()
    }

    val feIbApiService: FEIBApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BuildConfig.FUSION_ESSENCE_URL)
            .client(feIbHttp)
            .addConverterFactory(json.asConverterFactory(jsonMediaType))
            .build()
            .create(FEIBApiService::class.java)
    }

    val workerFactory by lazy {
        DelegatingWorkerFactory().apply {
            addFactory(AppWorkerFactory(this@AppContainer))
        }
    }
}