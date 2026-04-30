package com.example.studentmanagement.models

import android.content.Context
import android.net.Uri
import android.provider.ContactsContract
import androidx.navigation.NavController

data class StudentViewModel(
    var id: String?=null,
    var name: String?=null,
    var email: ContactsContract.CommonDataKinds.Email,
    var phone: String?=null,
    var gender: String?=null,
    var date_of_visit: String?,
    var imageUrl: String?=null,
    var age: String?=null,
) {
    fun uploadStudent(
        imageUri: Uri?,
        name: String,
        age: String,
        phone: String,
        gender: String,
        dateOfVisit: String,
        context: Context,
        navController: NavController
    ) {
    }
}