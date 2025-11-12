package edu.auburn.tigercheck.network

import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import edu.auburn.tigercheck.data.TemplateDto
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

// Emulator talking to dev machine's localhost:
private const val BASE_URL = "http://10.0.2.2:8000/"
// If you test on a real tablet on the same Wi-Fi, change to your laptop's LAN IP, e.g.:
// private const val BASE_URL = "http://192.168.1.23:8000/"

interface TemplateService {
    @GET("templates/api/{id}/")
    suspend fun getTemplate(@Path("id") id: Int): TemplateDto
}

object TemplateApi {
    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val client: OkHttpClient = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()

    val service: TemplateService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .client(client)
            .build()
            .create(TemplateService::class.java)
    }
}
