package com.example.studentmanagement.ui.theme.Screens.MpesaApi

import android.util.Base64
import android.util.Log
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.text.SimpleDateFormat
import java.util.*

object MpesaHelper {

    // ─── REPLACE THESE WITH YOUR DARAJA CREDENTIALS ───────────────────────────
    private const val CONSUMER_KEY    = "YOUR_CONSUMER_KEY"
    private const val CONSUMER_SECRET = "YOUR_CONSUMER_SECRET"
    private const val SHORTCODE       = "174379"          // Sandbox shortcode
    private const val PASSKEY         = "YOUR_LIPA_NA_MPESA_PASSKEY"
    private const val CALLBACK_URL    = "https://yourdomain.com/mpesa/callback"
    // ──────────────────────────────────────────────────────────────────────────

    // Use sandbox URL for testing; replace with live URL for production:
    // Live: "https://api.safaricom.co.ke/"
    private const val BASE_URL = "https://sandbox.safaricom.co.ke/"

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val apiService: MpesaApiService = retrofit.create(MpesaApiService::class.java)

    /** Generates the Base64-encoded credentials for OAuth */
    private fun getBasicAuthHeader(): String {
        val credentials = "$CONSUMER_KEY:$CONSUMER_SECRET"
        return "Basic " + Base64.encodeToString(credentials.toByteArray(), Base64.NO_WRAP)
    }

    /** Generates the current timestamp in yyyyMMddHHmmss format */
    private fun getTimestamp(): String {
        val sdf = SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault())
        return sdf.format(Date())
    }

    /** Generates the STK Push password: Base64(Shortcode + Passkey + Timestamp) */
    private fun generatePassword(timestamp: String): String {
        val raw = "$SHORTCODE$PASSKEY$timestamp"
        return Base64.encodeToString(raw.toByteArray(), Base64.NO_WRAP)
    }

    /**
     * Call this to trigger an STK Push to the user's phone.
     *
     * @param phoneNumber  Customer phone in format 254XXXXXXXXX
     * @param amount       Amount to charge (whole number as string, e.g. "100")
     * @param accountRef   Reference shown to user (e.g. order ID)
     * @param onSuccess    Called when STK push is sent successfully
     * @param onError      Called when something goes wrong
     */
    fun initiateStkPush(
        phoneNumber: String,
        amount: String,
        accountRef: String = "Payment",
        onSuccess: (StkPushResponse) -> Unit,
        onError: (String) -> Unit
    ) {
        // Step 1: Fetch Access Token
        apiService.getAccessToken(getBasicAuthHeader())
            .enqueue(object : Callback<AccessTokenResponse> {

                override fun onResponse(
                    call: Call<AccessTokenResponse>,
                    response: Response<AccessTokenResponse>
                ) {
                    val token = response.body()?.access_token
                    if (token == null) {
                        onError("Failed to get access token: ${response.errorBody()?.string()}")
                        return
                    }

                    // Step 2: Send STK Push with the token
                    val timestamp = getTimestamp()
                    val password  = generatePassword(timestamp)

                    val request = StkPushRequest(
                        BusinessShortCode = SHORTCODE,
                        Password          = password,
                        Timestamp         = timestamp,
                        Amount            = amount,
                        PartyA            = phoneNumber,
                        PartyB            = SHORTCODE,
                        PhoneNumber       = phoneNumber,
                        CallBackURL       = CALLBACK_URL,
                        AccountReference  = accountRef,
                        TransactionDesc   = "Payment for $accountRef"
                    )

                    apiService.initiateStkPush("Bearer $token", request)
                        .enqueue(object : Callback<StkPushResponse> {

                            override fun onResponse(
                                call: Call<StkPushResponse>,
                                response: Response<StkPushResponse>
                            ) {
                                val body = response.body()
                                if (response.isSuccessful && body?.ResponseCode == "0") {
                                    onSuccess(body)
                                } else {
                                    onError(
                                        "STK Push failed: ${
                                            body?.ResponseDescription
                                                ?: response.errorBody()?.string()
                                        }"
                                    )
                                }
                            }

                            override fun onFailure(call: Call<StkPushResponse>, t: Throwable) {
                                onError("Network error: ${t.message}")
                                Log.e("MpesaHelper", "STK Push failed", t)
                            }
                        })
                }

                override fun onFailure(call: Call<AccessTokenResponse>, t: Throwable) {
                    onError("Token fetch failed: ${t.message}")
                    Log.e("MpesaHelper", "Token error", t)
                }
            })
    }
}