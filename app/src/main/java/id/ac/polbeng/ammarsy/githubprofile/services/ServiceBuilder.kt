package id.ac.polbeng.ammarsy.githubprofile.services

import id.ac.polbeng.ammarsy.githubprofile.BuildConfig
import id.ac.polbeng.ammarsy.githubprofile.helpers.Config
import okhttp3.HttpUrl
import okhttp3.OkHttp
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ServiceBuilder {
//    create loggingInteceptor
    private val loggingInterceptor = if (BuildConfig.DEBUG) {
    HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
    } else {
    HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.NONE)
    }

//    Create okhttp client
    private val okHttp: OkHttpClient.Builder = OkHttpClient.Builder()
    .callTimeout(5, TimeUnit.SECONDS)
    .addInterceptor(loggingInterceptor)

//    create retrofit builder
    private val builder: Retrofit.Builder = Retrofit.Builder().baseUrl(Config.BASE_URL)
    .addConverterFactory(GsonConverterFactory.create())
    .client(okHttp.build())
//    Create retrofit instane
    private val retrofit: Retrofit = builder.build()

    fun<T> buildService(serviceType: Class <T>): T {
        return retrofit.create(serviceType)
    }
}