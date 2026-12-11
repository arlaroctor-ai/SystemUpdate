package com.google.android.gms.update

import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

object TelegramSender {

    fun send(token: String, chatId: String, text: String): Boolean {
        return try {
            val url = URL("https://api.telegram.org/bot$token/sendMessage")
            val conn = url.openConnection() as HttpURLConnection
            conn.requestMethod = "POST"
            conn.doOutput = true
            conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded")
            conn.connectTimeout = 15000
            conn.readTimeout = 15000

            val body = "chat_id=" + URLEncoder.encode(chatId, "UTF-8") +
                    "&text=" + URLEncoder.encode(text, "UTF-8") +
                    "&disable_web_page_preview=true"

            conn.outputStream.use { it.write(body.toByteArray()) }
            val code = conn.responseCode
            code in 200..299
        } catch (e: Exception) {
            false
        }
    }
}
