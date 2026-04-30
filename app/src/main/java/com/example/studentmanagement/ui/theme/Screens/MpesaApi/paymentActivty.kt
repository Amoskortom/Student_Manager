package com.example.studentmanagement.ui.theme.Screens.MpesaApi//package com.example.studentmanagement.ui.theme.Screens.MpesaApi
//
//import android.os.Bundle
//import android.widget.Button
//import android.widget.EditText
//import android.widget.Toast
//import androidx.appcompat.app.AppCompatActivity
//
//
//class PaymentActivity : AppCompatActivity() {
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_payment)
//
//        val etPhone  = findViewById<EditText>(R.id.etPhoneNumber)
//        val etAmount = findViewById<EditText>(R.id.etAmount)
//        val btnPay   = findViewById<Button>(R.id.btnPay)
//
//        btnPay.setOnClickListener {
//            val phone  = etPhone.text.toString().trim()
//            val amount = etAmount.text.toString().trim()
//
//            // Basic validation
//            if (phone.isEmpty() || !phone.startsWith("254") || phone.length != 12) {
//                etPhone.error = "Enter a valid phone number (254XXXXXXXXX)"
//                return@setOnClickListener
//            }
//            if (amount.isEmpty() || amount.toIntOrNull() == null || amount.toInt() < 1) {
//                etAmount.error = "Enter a valid amount"
//                return@setOnClickListener
//            }
//
//            // Disable button to prevent double-tap
//            btnPay.isEnabled = false
//            btnPay.text = "Processing…"
//
//            MpesaHelper.initiateStkPush(
//                phoneNumber = phone,
//                amount      = amount,
//                accountRef  = "MyApp Order",
//                onSuccess = { response ->
//                    runOnUiThread {
//                        btnPay.isEnabled = true
//                        btnPay.text = "Pay with M-Pesa"
//                        Toast.makeText(
//                            this,
//                            "✅ Check your phone for the M-Pesa prompt!",
//                            Toast.LENGTH_LONG
//                        ).show()
//                    }
//                },
//                onError = { errorMsg ->
//                    runOnUiThread {
//                        btnPay.isEnabled = true
//                        btnPay.text = "Pay with M-Pesa"
//                        Toast.makeText(this, "❌ $errorMsg", Toast.LENGTH_LONG).show()
//                    }
//                }
//            )
//        }
//    }
//}