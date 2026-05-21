package com.urbansales

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

class ApiClient {
    private val httpClient = HttpClient {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
            })
        }
    }

    suspend fun getZapatillas(): Result<List<Zapatilla>> = try {
        val response = httpClient.get(BASE_URL).body<ZapatillaCollection>()
        Result.success(response.member)
    } catch (e: Exception) {
        Result.failure(e)
    }

    companion object {
        private const val BASE_URL = "https://9d23-81-42-195-94.ngrok-free.app/api/zapatillas"
    }
}
