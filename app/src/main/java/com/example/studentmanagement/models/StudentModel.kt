package com.example.studentmanagement.models

enum class FeeStatus { PAID, PARTIAL, UNPAID }

data class Student(
    val id: String,
    val name: String,
    val grade: String,
    val email: String,
    val phone: String,
    val feeStatus: FeeStatus,
    val classFee: Double,
    val paidAmount: Double,
    val admissionDate: String,
    val imageUrl: String? = null
)
