package com.example.studentmanagement.data

import android.content.Context
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavController
import com.example.studentmanagement.models.StudentViewModel
import com.example.studentmanagement.navigation.ROUTE_DASHBOARD
import com.example.studentmanagement.navigation.ROUTE_STUDENT_LIST
import com.example.studentmanagement.ui.theme.Screens.dashboard.Student
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.OkHttp
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import java.io.InputStream

class PatientViewModel:ViewModel() {
    val cloudinaryUrl = "https://api.cloudinary.com/v1_1/dsu6kbf0c/image/upload"
    val uploadPreset = "Image_folder"

    fun uploadPatient(imageUri: Uri?,name:String,age:String,phone:String,illness:String,gender:String,date_of_visit:String,
                      context: Context,navController: NavController){

        viewModelScope.launch (Dispatchers.IO){
            try {
                val imageUrl = imageUri?.let { uploadToCloudinary(context,it) }
                val ref = FirebaseDatabase.getInstance().getReference("Patients").push()
                val patientData = mapOf(
                    "id" to ref.key,
                    "name" to name,
                    "age" to age,
                    "phone" to phone,
                    "illness" to illness,
                    "imageUrl" to imageUrl,
                    "gender" to gender,
                    "date_of_visit" to date_of_visit
                )
                ref.setValue(patientData).await()
                withContext(Dispatchers.Main){
                    Toast.makeText(context,"Patient saved Successfully",Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_DASHBOARD)
                }

            }catch (e: Exception){
                withContext(Dispatchers.Main){
                    Toast.makeText(context,"Patient not saved",Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun uploadToCloudinary(context:Context,uri: Uri):String{
        val contentResolver = context.contentResolver
        val inputStream: InputStream? = contentResolver.openInputStream(uri)
        val fileBytes = inputStream?.readBytes() ?: throw  Exception("Image read failed")
        val requestBody = MultipartBody.Builder().setType(MultipartBody.FORM)
            .addFormDataPart("file","image.jpg",
                RequestBody.create("image/*".toMediaTypeOrNull(),fileBytes))
            .addFormDataPart("upload_preset",uploadPreset).build()
        val request = Request.Builder().url(cloudinaryUrl).post(requestBody).build()
        val response = OkHttpClient().newCall(request).execute()
        if(!response.isSuccessful) throw Exception("Upload failed")
        val responseBody = response.body?.string()
        val secureUrl = Regex("\"secure_url\":\"(.*?)\"")
            .find(responseBody ?: "")?.groupValues?.get(1)
        return secureUrl ?: throw Exception("Failed to get image URL")
    }

    private val _patients = mutableStateListOf<StudentViewModel>()
    val patients: List<StudentViewModel> get() = _patients


//    fun fetchPatient(context: Context) {
//        val ref = FirebaseDatabase.getInstance().getReference("Student")
//        ref.get().addOnSuccessListener { snapshot ->
//            _student.clear()
//            for (child in snapshot.children) {
//                val patient = child.getValue(Student::class.java)
//                patient?.let {
//                    it.id = child.key ?: ""
//                    _student.add(it)
//                }
//            }
//        }.addOnFailureListener {
//            Toast.makeText(context, "Failed to load patient", Toast.LENGTH_LONG).show()
//        }}
    fun updateStudent(
        patientId: String,
        imageUri: Uri?,
        name: String,
        age: String,
        phone: String,
        illness: String,
        gender: String,
        date_of_visit: String,
        context: Context,
        navController: NavController
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val imageUrl = imageUri?.let { uploadToCloudinary(context, it) }

                val updatedData = mapOf(
                    "id" to patientId,
                    "name" to name,
                    "age" to age,
                    "phone" to phone,
                    "illness" to illness,
                    "imageUrl" to imageUrl,
                    "gender" to gender,
                    "date_of_visit" to date_of_visit
                )

                val ref = FirebaseDatabase.getInstance()
                    .getReference("Patients")
                    .child(patientId)

                ref.updateChildren(updatedData).await()

                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Student updated successfully", Toast.LENGTH_LONG).show()
                    navController.navigate(ROUTE_STUDENT_LIST)
                }

            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(context, "Student not updated", Toast.LENGTH_LONG).show()
                }
            }
        }
    }


}
