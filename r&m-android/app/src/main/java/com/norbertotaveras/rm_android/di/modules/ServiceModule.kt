package com.norbertotaveras.rm_android.di.modules

import com.google.gson.GsonBuilder
import com.norbertotaveras.rm_android.BuildConfig
import com.norbertotaveras.rm_android.data.remote.character.RickAndMortyService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import java.util.concurrent.TimeUnit
import javax.inject.Singleton
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {
    @Singleton
    @get:Provides
    val rickAndMortyService: RickAndMortyService by lazy {
        buildService(
            clazz = RickAndMortyService::class.java,
            baseUrl = BuildConfig.BASE_URL,
        )
    }

    private fun <T> buildService(clazz: Class<T>, baseUrl: String): T {
        val gson = GsonBuilder().create()
        val client =
            OkHttpClient.Builder()
                .connectTimeout(30L, TimeUnit.SECONDS)
                .readTimeout(30L, TimeUnit.SECONDS)
                .callTimeout(30L, TimeUnit.SECONDS)
                .build()
        val retrofit =
            Retrofit.Builder()
                .baseUrl(baseUrl)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create(gson))
                .build()
        return retrofit.create(clazz)
    }
}
