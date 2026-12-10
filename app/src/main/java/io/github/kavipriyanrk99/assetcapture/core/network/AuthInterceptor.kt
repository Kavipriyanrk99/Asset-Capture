package io.github.kavipriyanrk99.assetcapture.core.network

import androidx.browser.trusted.TokenStore
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(private val tokenStore: TokenStore?) : Interceptor {
    companion object {
        const val AUTH_HEADER = "Authorization"
    }

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val requestWithAuthHeader = originalRequest
            .newBuilder()
            .addHeader(AUTH_HEADER, tokenStore?.load()?.toString() ?: "")
            .build()

        return chain.proceed(requestWithAuthHeader)
    }
}