package io.github.arhor.dnd.companion.data

import android.util.Log
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL

class HTTPDataHandler {
    fun getHttpData(urlString: String): String? {
        try {
            val url = URL(urlString)
            val connection = url.openConnection() as HttpURLConnection

            try {
                val responseCode = connection.responseCode
                if (responseCode == 200) {
                    return buildString {
                        connection.inputStream.bufferedReader().use {
                            while (true) {
                                append(it.readLine() ?: break)
                            }
                        }
                    }
                } else {
                    Log.d(TAG, "Request failed with response code: $responseCode")
                }
            } finally {
                connection.disconnect()
            }
        } catch (e: IOException) {
            Log.e(TAG, "Failed to fetch data from URL", e)
        }
        return null
    }

    companion object {
        private const val TAG = "HTTPDataHandler"
    }
}
