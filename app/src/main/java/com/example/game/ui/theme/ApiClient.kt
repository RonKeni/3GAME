package com.example.game.ui.theme

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.content.TextContent
import io.ktor.http.isSuccess
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import java.security.cert.X509Certificate
import javax.net.ssl.X509TrustManager


object ApiClient {private const val POST_URL = "https://foolstack.ru/ic-students/send-data/"
    private const val GET_URL = "https://foolstack.ru/ic-students/get-data/"

    private const val PROJECT_NAME = "Nekita_Game_Project"

    private val client = HttpClient(CIO) {
        install(HttpTimeout) {
            requestTimeoutMillis = 5000
            connectTimeoutMillis = 3000
            socketTimeoutMillis = 5000
        }

        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                isLenient = true
            })
        }

        engine {
            https {
                trustManager = object : X509TrustManager {
                    override fun checkClientTrusted(pChain: Array<out X509Certificate>?, authType: String?) {}
                    override fun checkServerTrusted(pChain: Array<out X509Certificate>?, authType: String?) {}
                    override fun getAcceptedIssuers(): Array<X509Certificate> = arrayOf()
                }
            }
        }
    }

    suspend fun getResults(userName: String): ResultsResponse {
        return client.get(GET_URL) {
            parameter("userName", userName)
            parameter("project", PROJECT_NAME)
        }.body()
    }

    suspend fun sendResult(score: Int, userName: String): Boolean {
        val json = buildJsonObject {
            put("project", PROJECT_NAME)
            put("userName", userName)
            put("userResult", score)
        }.toString()

        println("API SEND JSON: $json")

        val response = client.post(POST_URL) {
            setBody(TextContent(json, ContentType.Application.Json))
        }

        println("API POST: ${response.status} ${response.bodyAsText().replace("\n", " ")}")
        return response.status.isSuccess()
    }
}