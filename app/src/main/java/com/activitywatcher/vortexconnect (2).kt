
package com.activitywatcher

import android.Manifest
import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import android.provider.Settings
import android.util.Log
import org.json.JSONObject
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.util.UUID
import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicBoolean
import javax.net.ssl.HttpsURLConnection
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManagerFactory
import javax.net.ssl.X509TrustManager
import java.security.KeyStore

/**
 * VÓRTEX CONNECT
 *
 * Gerencia permissões, identidade, pareamento e transporte
 * de eventos autorizados para o backend.
 *
 * O backend deve implementar os endpoints documentados
 * abaixo e autenticar cada dispositivo.
 */
object VortexConnection {

    private const val TAG = "VortexConnection"
    private const val PREFS = "vortex_connection"

    // Substituir pela URL HTTPS real do backend.
    private const val SERVER_URL = "https://SEU-SERVIDOR.onrender.com"

    private val executor = Executors.newSingleThreadExecutor()
    private val connected = AtomicBoolean(false)

    data class AccessStatus(
        val notifications: Boolean,
        val sms: Boolean,
        val calls: Boolean,
        val phoneState: Boolean
    ) {
        val ready: Boolean
            get() = notifications && sms && calls && phoneState
    }

    data class ConnectionStatus(
        val paired: Boolean,
        val connected: Boolean,
        val deviceId: String
    )

    interface Callback {
        fun onSuccess(message: String)
        fun onError(message: String)
    }

    /**
     * Verifica os acessos concedidos pelo Android.
     */
    fun checkAccess(context: Context): AccessStatus {

        val component = ComponentName(
            context,
            NotifListener::class.java
        ).flattenToString()

        val listeners = Settings.Secure.getString(
            context.contentResolver,
            Settings.Secure.ENABLED_NOTIFICATION_LISTENERS
        ) ?: ""

        val notificationAccess = listeners
            .split(":")
            .any { it.equals(component, true) }

        fun granted(permission: String): Boolean {
            return context.checkSelfPermission(permission) ==
                PackageManager.PERMISSION_GRANTED
        }

        return AccessStatus(
            notifications = notificationAccess,
            sms = granted(Manifest.permission.READ_SMS) &&
                  granted(Manifest.permission.RECEIVE_SMS),
            calls = granted(Manifest.permission.READ_CALL_LOG),
            phoneState = granted(Manifest.permission.READ_PHONE_STATE)
        )
    }

    /**
     * Identificador aleatório persistente desta instalação.
     * Não utiliza IMEI nem identificadores sensíveis do aparelho.
     */
    fun deviceId(context: Context): String {
        val prefs = context.getSharedPreferences(
            PREFS,
            Context.MODE_PRIVATE
        )

        val existing = prefs.getString("device_id", null)
        if (existing != null) return existing

        val generated = UUID.randomUUID().toString()

        prefs.edit()
            .putString("device_id", generated)
            .apply()

        return generated
    }

    /**
     * Estado local. A conexão só é verdadeira depois
     * de uma resposta válida do servidor.
     */
    fun status(context: Context): ConnectionStatus {
        return ConnectionStatus(
            paired = context.getSharedPreferences(PREFS, 0)
                .getBoolean("paired", false),
            connected = connected.get(),
            deviceId = deviceId(context)
        )
    }

    /**
     * Solicita pareamento usando um código temporário
     * fornecido pelo backend ao usuário.
     *
     * Endpoint esperado:
     * POST /api/pair
     *
     * Resposta esperada:
     * {"device_token":"TOKEN"}
     */
    fun pair(
        context: Context,
        pairingCode: String,
        callback: Callback
    ) {
        if (pairingCode.isBlank()) {
            callback.onError("Código de pareamento inválido.")
            return
        }

        executor.execute {
            try {
                val body = JSONObject().apply {
                    put("device_id", deviceId(context))
                    put("pairing_code", pairingCode)
                    put("platform", "android")
                }

                val response = request(
                    "/api/pair",
                    "POST",
                    body.toString(),
                    null
                )

                val token = response.optString("device_token")

                if (token.isBlank()) {
                    callback.onError(
                        "Servidor não retornou credencial válida."
                    )
                    return@execute
                }

                context.getSharedPreferences(PREFS, 0)
                    .edit()
                    .putString("device_token", token)
                    .putBoolean("paired", true)
                    .apply()

                callback.onSuccess("Dispositivo pareado.")
            } catch (e: Exception) {
                Log.e(TAG, "Falha no pareamento", e)
                callback.onError(
                    e.message ?: "Não foi possível parear."
                )
            }
        }
    }

    /**
     * Verifica a credencial com o backend.
     *
     * Endpoint esperado:
     * GET /api/device/status
     */
    fun connect(context: Context, callback: Callback) {
        executor.execute {
            try {
                val token = getToken(context)
                    ?: throw IOException("Dispositivo não pareado.")

                val response = request(
                    "/api/device/status",
                    "GET",
                    null,
                    token
                )

                if (!response.optBoolean("authenticated")) {
                    throw IOException("Autenticação recusada.")
                }

                connected.set(true)
                callback.onSuccess("Conexão autenticada.")
            } catch (e: Exception) {
                connected.set(false)
                Log.e(TAG, "Falha na conexão", e)
                callback.onError(
                    e.message ?: "Falha na conexão."
                )
            }
        }
    }

    /**
     * Transmite somente eventos explicitamente selecionados
     * pelo aplicativo para envio ao backend.
     *
     * Endpoint esperado:
     * POST /api/events
     */
    fun sendEvent(
        context: Context,
        event: JSONObject,
        callback: Callback
    ) {
        executor.execute {
            try {
                val token = getToken(context)
                    ?: throw IOException("Dispositivo não pareado.")

                if (!connected.get()) {
                    throw IOException("Dispositivo desconectado.")
                }

                val payload = JSONObject().apply {
                    put("device_id", deviceId(context))
                    put("event", event)
                }

                request(
                    "/api/events",
                    "POST",
                    payload.toString(),
                    token
                )

                callback.onSuccess("Evento transmitido.")
            } catch (e: Exception) {
                Log.e(TAG, "Falha no envio do evento", e)
                callback.onError(
                    e.message ?: "Falha no envio."
                )
            }
        }
    }

    /**
     * Revoga o pareamento local e encerra o estado conectado.
     * A revogação remota deverá ser implementada no backend.
     */
    fun disconnect(context: Context) {
        connected.set(false)

        context.getSharedPreferences(PREFS, 0)
            .edit()
            .remove("device_token")
            .putBoolean("paired", false)
            .apply()
    }

    private fun getToken(context: Context): String? {
        return context.getSharedPreferences(PREFS, 0)
            .getString("device_token", null)
    }

    /**
     * Comunicação HTTPS com validação TLS padrão do Android.
     * Nunca desativar a validação de certificados.
     */
    private fun request(
        path: String,
        method: String,
        body: String?,
        token: String?
    ): JSONObject {

        if (!SERVER_URL.startsWith("https://") ||
            SERVER_URL.contains("SEU-SERVIDOR")) {
            throw IOException("Configure a URL HTTPS do servidor.")
        }

        val connection = URL(
            SERVER_URL.trimEnd('/') + path
        ).openConnection() as HttpsURLConnection

        try {
            connection.requestMethod = method
            connection.connectTimeout = 15000
            connection.readTimeout = 15000
            connection.setRequestProperty(
                "Accept",
                "application/json"
            )

            if (token != null) {
                connection.setRequestProperty(
                    "Authorization",
                    "Bearer $token"
                )
            }

            if (body != null) {
                connection.doOutput = true
                connection.setRequestProperty(
                    "Content-Type",
                    "application/json; charset=utf-8"
                )

                connection.outputStream.use {
                    it.write(body.toByteArray(Charsets.UTF_8))
                }
            }

            val code = connection.responseCode
            val stream = if (code in 200..299) {
                connection.inputStream
            } else {
                connection.errorStream
            }

            val responseText = stream?.bufferedReader()?.use {
                it.readText()
            } ?: ""

            if (code !in 200..299) {
                throw IOException(
                    "Servidor respondeu HTTP $code: $responseText"
                )
            }

            return if (responseText.isBlank()) {
                JSONObject()
            } else {
                JSONObject(responseText)
            }
        } finally {
            connection.disconnect()
        }
    }
}
