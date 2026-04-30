//package com.example.studentmanagement.ui.theme.Screens.student
//
//import android.net.Uri
//import androidx.activity.compose.rememberLauncherForActivityResult
//import androidx.activity.result.contract.ActivityResultContracts
//import androidx.compose.foundation.Image
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Box
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.size
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.foundation.text.KeyboardOptions
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.Email
//import androidx.compose.material.icons.filled.Person
//import androidx.compose.material.icons.filled.Phone
//import androidx.compose.material3.Button
//import androidx.compose.material3.CircularProgressIndicator
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.Icon
//import androidx.compose.material3.OutlinedTextField
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.TopAppBar
//import androidx.compose.material3.TopAppBarDefaults
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.layout.ContentScale
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import coil.compose.rememberAsyncImagePainter
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.text.input.KeyboardType
//import androidx.lifecycle.viewmodel.compose.viewModel
//import androidx.navigation.NavController
//import androidx.navigation.compose.rememberNavController
//import com.example.studentmanagement.models.StudentViewModel
//
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun AddStudentScreen(navController: NavController) {
//    var name by remember { mutableStateOf("") }
//    var phone by remember { mutableStateOf("") }
//    var age by remember { mutableStateOf("") }
//    var illness by remember { mutableStateOf("") }
//    var imageUri by remember { mutableStateOf<Uri?>(null) }
//    var gender by remember { mutableStateOf("") }
//    var dateOfVisit by remember { mutableStateOf("") }  // ✅ camelCase fix
//    var isLoading by remember { mutableStateOf(false) }  // ✅ loading state
//
//    // ✅ Validation error states
//    var nameError by remember { mutableStateOf(false) }
//    var phoneError by remember { mutableStateOf(false) }
//    var ageError by remember { mutableStateOf(false) }
//
//    val launcher = rememberLauncherForActivityResult(
//        contract = ActivityResultContracts.GetContent()
//    ) { uri: Uri? -> imageUri = uri }
//
//    val StudentViewModel: StudentViewModel = viewModel()
//    val context = LocalContext.current
//
//    // ✅ Validation function
//    fun validateAndSave() {
//        nameError = name.isBlank()
//        phoneError = phone.isBlank() || phone.length < 10
//        ageError = age.isBlank() || age.toIntOrNull() == null
//
//        if (!nameError && !phoneError && !ageError) {
//            isLoading = true
//            StudentViewModel.uploadStudent(
//                imageUri, name, age, phone,
//                illness, gender,  context, navController
//            )
//        }
//    }
//
//    Scaffold(
//        topBar = {
//            TopAppBar(
//                title = { Text("Add Student") },
//                colors = TopAppBarDefaults.topAppBarColors(
//                    containerColor = Color.Blue,
//                    titleContentColor = Color.White
//                )
//            )
//        }
//    ) { padding ->
//
//        // ✅ Scrollable column to prevent fields from being cut off
//        Column(
//            modifier = Modifier
//                .padding(padding)
//                .fillMaxSize()
//                .verticalScroll(rememberScrollState())
//                .padding(16.dp),
//            verticalArrangement = Arrangement.spacedBy(8.dp)  // ✅ consistent spacing
//        ) {
//            // Image picker
//            Box(
//                modifier = Modifier
//                    .size(120.dp)
//                    .align(Alignment.CenterHorizontally),
//                contentAlignment = Alignment.Center
//            ) {
//                if (imageUri != null) {
//                    Image(
//                        painter = rememberAsyncImagePainter(imageUri),
//                        contentDescription = "Selected photo",
//                        modifier = Modifier.fillMaxSize(),
//                        contentScale = ContentScale.Crop
//                    )
//                } else {
//                    Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(80.dp))
//                }
//            }
//
//            Button(
//                onClick = { launcher.launch("image/*") },
//                modifier = Modifier.align(Alignment.CenterHorizontally)
//            ) {
//                Text("Select Image")
//            }
//
//            // ✅ All fields now have correct labels, full width, and error states
//            OutlinedTextField(
//                value = name,
//                onValueChange = { name = it; nameError = false },
//                label = { Text("Student Name") },         // ✅ fixed label
//                placeholder = { Text("Enter full name") },
//                leadingIcon = { Icon(Icons.Default.Person, null) },
//                isError = nameError,
//                supportingText = { if (nameError) Text("Name is required", color = Color.Red) },
//                modifier = Modifier.fillMaxWidth()        // ✅ full width
//            )
//
//            OutlinedTextField(
//                value = age,
//                onValueChange = { age = it; ageError = false },
//                label = { Text("Student Email") },
//                placeholder = { Text("Enter email") },
//                leadingIcon = { Icon(Icons.Default.Email, null) },
//                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), // ✅ number keyboard
//                isError = ageError,
//                supportingText = { if (ageError) Text("Enter a valid email", color = Color.Red) },
//                modifier = Modifier.fillMaxWidth()
//            )
//
//            OutlinedTextField(
//                value = phone,
//                onValueChange = { phone = it; phoneError = false },
//                label = { Text("Phone Number") },
//                placeholder = { Text("Enter phone number") },
//                leadingIcon = { Icon(Icons.Default.Phone, null) },
//                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone), // ✅ phone keyboard
//                isError = phoneError,
//                supportingText = { if (phoneError) Text("Enter a valid phone number", color = Color.Red) },
//                modifier = Modifier.fillMaxWidth()
//            )
//
//            OutlinedTextField(
//                value = gender,
//                onValueChange = { gender = it },
//                label = { Text("Gender") },               // ✅ fixed typo "gander" -> "Gender"
//                placeholder = { Text("e.g. Male / Female") },
//                leadingIcon = { Icon(Icons.Default.Person, null) },
//                modifier = Modifier.fillMaxWidth()
//            )
//
//            OutlinedTextField(
//                value = dateOfVisit,
//                onValueChange = { dateOfVisit = it },
//                label = { Text("Date of Visit") },        // ✅ fixed label
//                placeholder = { Text("e.g. 2025-04-17") },
//                leadingIcon = { Icon(Icons.Default.Person, null) },
//                modifier = Modifier.fillMaxWidth()
//            )
//
//            // ✅ Loading indicator or Save button
//            if (isLoading) {
//                CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
//            } else {
//                Button(
//                    onClick = { validateAndSave() },
//                    modifier = Modifier.fillMaxWidth(),
//                    shape = RoundedCornerShape(10.dp)
//                ) {
//                    Text("Save Student")
//                }
//            }
//        }
//    }
//}
//@Composable
//@Preview(showBackground = true)
//fun AddStudentPreview() {
//    AddStudentScreen(rememberNavController())
//}
//
//
