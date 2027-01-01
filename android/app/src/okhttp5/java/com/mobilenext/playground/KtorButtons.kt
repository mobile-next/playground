package com.mobilenext.playground

import android.widget.Button
import android.widget.TextView
import com.mobilenext.playground.shared.KtorRequests

// Each request has a result of its own, so both can run at once, and a test sees when a
// network tool gives one the response of the other.
fun NetworkActivity.setUpKtorButtons() {
    findViewById<Button>(R.id.btn_ktor_get).setOnClickListener {
        val show = showIn(R.id.ktor_get_result, "ktor GET")
        KtorRequests.get(NetworkActivity.GET_URL, show)
    }
    findViewById<Button>(R.id.btn_ktor_post).setOnClickListener {
        val show = showIn(R.id.ktor_post_result, "ktor POST")
        KtorRequests.post(NetworkActivity.POST_URL, NetworkActivity.POST_BODY, show)
    }
}

private fun NetworkActivity.showIn(id: Int, label: String): (String) -> Unit {
    val view = findViewById<TextView>(id)
    val show = { text: String -> showResult(view, "$label ${compact(text)}") }
    show("pending")
    return show
}
