package com.example.studentmanagement.ui.theme.Screens.MpesaApi

import retrofit2.Call
import retrofit2.http.*

data class AccessTokenResponse(
    val access_token: String,
    val expires_in: String
)

data class StkPushRequest(
    val BusinessShortCode: String,
    val Password: String,
    val Timestamp: String,
    val TransactionType: String = "CustomerPayBillOnline",
    val Amount: String,
    val PartyA: String,       // Customer phone number e.g. 254712345678
    val PartyB: String,       // Business shortcode
    val PhoneNumber: String,  // Customer phone number
    val CallBackURL: String,
    val AccountReference: String,
    val TransactionDesc: String
)

data class StkPushResponse(
    val MerchantRequestID: String?,
    val CheckoutRequestID: String?,
    val ResponseCode: String?,
    val ResponseDescription: String?,
    val CustomerMessage: String?
)

interface MpesaApiService {

    // Step 1: Get OAuth token (Basic Auth with Consumer Key:Secret in Base64)
    @GET("oauth/v1/generate?grant_type=client_credentials")
    fun getAccessToken(
        @Header("Authorization") authHeader: String
    ): Call<AccessTokenResponse>

    // Step 2: Initiate STK Push
    @POST("mpesa/stkpush/v1/processrequest")
    fun initiateStkPush(
        @Header("Authorization") authHeader: String,
        @Body request: StkPushRequest
    ): Call<StkPushResponse>
}