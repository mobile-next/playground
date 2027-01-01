package com.mobilenext.playground.shared

import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.client.statement.bodyAsText
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch

/** Sends the requests of the Network screen with one Ktor client, which lives as long as the app. */
object KtorRequests {
    private val client = HttpClient()
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    /** Calls [onResult] on any thread, with "<status> <body>" or "error: <message>". */
    fun get(url: String, onResult: (String) -> Unit) = send(onResult) { client.get(url) }

    /** Sends [json] and calls [onResult] like [get] does. */
    fun post(url: String, json: String, onResult: (String) -> Unit) = send(onResult) {
        client.post(url) {
            contentType(ContentType.Application.Json)
            setBody(json)
        }
    }

    private fun send(onResult: (String) -> Unit, request: suspend () -> HttpResponse) {
        scope.launch {
            val result = try {
                val response = request()
                "${response.status.value} ${response.bodyAsText()}"
            } catch (e: Throwable) {
                "error: ${e.message}"
            }
            onResult(result)
        }
    }
}
