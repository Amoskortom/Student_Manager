package com.example.studentmanagement.ui.theme.Screens.registration

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.studentmanagement.data.StudentViewModel
import com.example.studentmanagement.models.FeeStatus
import com.example.studentmanagement.models.Student
import com.example.studentmanagement.ui.theme.Screens.dashboard.*

val gradeOptions     = listOf("Grade 1","Grade 2","Grade 3","Grade 4","Grade 5","Grade 6","Grade 7","Grade 8","Grade 9","Grade 10","Grade 11","Grade 12")
val feeStatusOptions = listOf("Paid", "Partial", "Unpaid")
val ErrorRed         = Color(0xFFB71C1C)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentRegistrationScreen(
    navController : NavController,
    viewModel     : StudentViewModel = viewModel()
) {
    var fullName          by remember { mutableStateOf("") }
    var email             by remember { mutableStateOf("") }
    var phone             by remember { mutableStateOf("") }
    var selectedGrade     by remember { mutableStateOf("") }
    var admissionDate     by remember { mutableStateOf("") }
    var classFee          by remember { mutableStateOf("") }
    var paidAmount        by remember { mutableStateOf("") }
    var selectedFeeStatus by remember { mutableStateOf("") }
    var gradeExpanded     by remember { mutableStateOf(false) }
    var feeStatusExpanded by remember { mutableStateOf(false) }
    var nameError         by remember { mutableStateOf<String?>(null) }
    var emailError        by remember { mutableStateOf<String?>(null) }
    var phoneError        by remember { mutableStateOf<String?>(null) }
    var gradeError        by remember { mutableStateOf<String?>(null) }
    var admissionError    by remember { mutableStateOf<String?>(null) }
    var classFeeError     by remember { mutableStateOf<String?>(null) }
    var paidAmountError   by remember { mutableStateOf<String?>(null) }
    var feeStatusError    by remember { mutableStateOf<String?>(null) }
    var showSuccessDialog by remember { mutableStateOf(false) }

    val avatarLetter = fullName.trim().firstOrNull()?.uppercaseChar()?.toString() ?: "?"

    fun validate(): Boolean {
        var valid = true
        nameError      = if (fullName.isBlank()) { valid = false; "Name is required" } else null
        emailError     = when { email.isBlank() -> { valid = false; "Email is required" }; !email.contains("@") -> { valid = false; "Enter a valid email" }; else -> null }
        phoneError     = when { phone.isBlank() -> { valid = false; "Phone is required" }; phone.length < 10 -> { valid = false; "Enter a valid phone number" }; else -> null }
        gradeError     = if (selectedGrade.isBlank())    { valid = false; "Please select a grade" }      else null
        admissionError = if (admissionDate.isBlank())    { valid = false; "Admission date is required" } else null
        classFeeError  = when { classFee.isBlank() -> { valid = false; "Class fee is required" }; classFee.toDoubleOrNull() == null -> { valid = false; "Enter a valid amount" }; else -> null }
        paidAmountError = when {
            paidAmount.isBlank()                                                                         -> { valid = false; "Paid amount is required" }
            paidAmount.toDoubleOrNull() == null                                                          -> { valid = false; "Enter a valid amount" }
            (paidAmount.toDoubleOrNull() ?: 0.0) > (classFee.toDoubleOrNull() ?: 0.0)                   -> { valid = false; "Paid cannot exceed class fee" }
            else -> null
        }
        feeStatusError = if (selectedFeeStatus.isBlank()) { valid = false; "Please select fee status" } else null
        return valid
    }

    fun registerStudent() {
        if (!validate()) return
        val feeStatusEnum = when (selectedFeeStatus) { "Paid" -> FeeStatus.PAID; "Partial" -> FeeStatus.PARTIAL; else -> FeeStatus.UNPAID }
        viewModel.addStudent(Student(
            id = viewModel.generateId(), name = fullName.trim(), grade = selectedGrade,
            email = email.trim(), phone = phone.trim(), feeStatus = feeStatusEnum,
            classFee = classFee.toDouble(), paidAmount = paidAmount.toDouble(), admissionDate = admissionDate.trim()
        ))
        showSuccessDialog = true
    }

    if (showSuccessDialog) {
        AlertDialog(
            onDismissRequest = { showSuccessDialog = false },
            containerColor   = CardWhite,
            icon = {
                Box(modifier = Modifier.size(56.dp).clip(CircleShape).background(AccentGreen.copy(alpha = 0.12f)), contentAlignment = Alignment.Center) {
                    Icon(Icons.Default.CheckCircle, null, tint = AccentGreen, modifier = Modifier.size(32.dp))
                }
            },
            title = { Text("Student Registered!", fontWeight = FontWeight.Bold, color = TextDark, textAlign = TextAlign.Center) },
            text  = { Text("$fullName has been successfully registered in $selectedGrade.", color = TextGray, textAlign = TextAlign.Center, fontSize = 14.sp) },
            confirmButton = {
                Button(
                    onClick = { showSuccessDialog = false; navController.navigate("dashboard") { popUpTo("dashboard") { inclusive = false } } },
                    colors  = ButtonDefaults.buttonColors(containerColor = AccentGreen),
                    shape   = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Back to Dashboard") }
            },
            dismissButton = {
                OutlinedButton(
                    onClick = { showSuccessDialog = false; fullName = ""; email = ""; phone = ""; selectedGrade = ""; admissionDate = ""; classFee = ""; paidAmount = ""; selectedFeeStatus = "" },
                    shape   = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Add Another Student", color = PrimaryBlue) }
            },
            shape = RoundedCornerShape(20.dp)
        )
    }

    Scaffold(
        containerColor = BackgroundGray,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Register Student", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.White)
                        Text("Fill in all required fields", fontSize = 12.sp, color = Color.White.copy(alpha = 0.75f))
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PrimaryBlue)
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(paddingValues).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { Spacer(Modifier.height(4.dp)) }

            // Live preview card
            item {
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = CardWhite), elevation = CardDefaults.cardElevation(3.dp)) {
                    Row(modifier = Modifier.fillMaxWidth().background(Brush.horizontalGradient(listOf(PrimaryBlue, LightBlue))).padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(64.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.25f)).border(2.dp, Color.White.copy(alpha = 0.6f), CircleShape), contentAlignment = Alignment.Center) {
                            Text(avatarLetter, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 28.sp)
                        }
                        Spacer(Modifier.width(16.dp))
                        Column {
                            Text(if (fullName.isBlank()) "New Student" else fullName, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Text(if (selectedGrade.isBlank()) "Grade not selected" else selectedGrade, color = Color.White.copy(0.8f), fontSize = 13.sp)
                            if (selectedFeeStatus.isNotBlank()) {
                                Spacer(Modifier.height(4.dp))
                                Box(modifier = Modifier.clip(RoundedCornerShape(20.dp)).background(Color.White.copy(0.2f)).padding(horizontal = 10.dp, vertical = 3.dp)) {
                                    Text(selectedFeeStatus, color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }
                }
            }

            item { SectionHeader(Icons.Default.Person, "Personal Information") }
            item {
                FormCard {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        FormTextField(fullName, { fullName = it; nameError = null }, "Full Name", "e.g. Alice Wanjiru", Icons.Default.Person, nameError, KeyboardType.Text)
                        FormTextField(email, { email = it; emailError = null }, "Email Address", "e.g. alice@mail.com", Icons.Default.Email, emailError, KeyboardType.Email)
                        FormTextField(phone, { phone = it; phoneError = null }, "Phone Number", "e.g. +254 712 000 001", Icons.Default.Phone, phoneError, KeyboardType.Phone)
                    }
                }
            }

            item { SectionHeader(Icons.Default.List, "Academic Information") }
            item {
                FormCard {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        DropdownFormField("Grade / Class", "Select grade", Icons.Default.List, selectedGrade, gradeOptions, gradeExpanded, { gradeExpanded = it }, { selectedGrade = it; gradeExpanded = false; gradeError = null }, gradeError)
                        FormTextField(admissionDate, { admissionDate = it; admissionError = null }, "Admission Date", "e.g. Jan 12, 2024", Icons.Default.DateRange, admissionError, KeyboardType.Text)
                    }
                }
            }

            item { SectionHeader(Icons.Default.Star, "Fee Information") }
            item {
                FormCard {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        FormTextField(classFee, { classFee = it; classFeeError = null }, "Class Fee (KES)", "e.g. 45000", Icons.Default.Star, classFeeError, KeyboardType.Decimal)
                        FormTextField(paidAmount, { paidAmount = it; paidAmountError = null }, "Amount Paid (KES)", "e.g. 20000", Icons.Default.CheckCircle, paidAmountError, KeyboardType.Decimal)
                        val feeVal = classFee.toDoubleOrNull() ?: 0.0
                        val paidVal = paidAmount.toDoubleOrNull() ?: 0.0
                        if (feeVal > 0 || paidVal > 0) {
                            val balance = (feeVal - paidVal).coerceAtLeast(0.0)
                            Row(
                                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).background(if (balance <= 0) AccentGreen.copy(0.08f) else AccentOrange.copy(0.08f)).padding(14.dp, 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Outstanding Balance", fontSize = 13.sp, color = TextGray, fontWeight = FontWeight.Medium)
                                Text("KES ${"%,.0f".format(balance)}", fontSize = 14.sp, color = if (balance <= 0) AccentGreen else AccentOrange, fontWeight = FontWeight.Bold)
                            }
                        }
                        DropdownFormField("Fee Status", "Select fee status", Icons.Default.Info, selectedFeeStatus, feeStatusOptions, feeStatusExpanded, { feeStatusExpanded = it }, { selectedFeeStatus = it; feeStatusExpanded = false; feeStatusError = null }, feeStatusError)
                    }
                }
            }

            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(onClick = { registerStudent() }, modifier = Modifier.fillMaxWidth().height(52.dp), colors = ButtonDefaults.buttonColors(containerColor = AccentGreen), shape = RoundedCornerShape(14.dp), elevation = ButtonDefaults.buttonElevation(4.dp)) {
                        Icon(Icons.Default.Add, null, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Register Student", fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth().height(48.dp), shape = RoundedCornerShape(14.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = PrimaryBlue)) {
                        Text("Cancel", fontSize = 15.sp, fontWeight = FontWeight.Medium)
                    }
                }
            }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
fun SectionHeader(icon: ImageVector, title: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(32.dp).clip(RoundedCornerShape(8.dp)).background(PrimaryBlue.copy(0.10f)), contentAlignment = Alignment.Center) {
            Icon(icon, null, tint = PrimaryBlue, modifier = Modifier.size(18.dp))
        }
        Spacer(Modifier.width(10.dp))
        Text(title, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = TextDark)
    }
}

@Composable
fun FormCard(content: @Composable ColumnScope.() -> Unit) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = CardWhite), elevation = CardDefaults.cardElevation(2.dp)) {
        Column(modifier = Modifier.padding(16.dp), content = content)
    }
}

@Composable
fun FormTextField(value: String, onValueChange: (String) -> Unit, label: String, placeholder: String, icon: ImageVector, error: String? = null, keyboardType: KeyboardType = KeyboardType.Text) {
    Column {
        Text(label, fontSize = 12.sp, color = TextGray, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 4.dp))
        OutlinedTextField(
            value = value, onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = TextGray.copy(0.6f), fontSize = 14.sp) },
            leadingIcon = { Icon(icon, label, tint = if (error != null) ErrorRed else PrimaryBlue, modifier = Modifier.size(20.dp)) },
            isError = error != null,
            supportingText = if (error != null) ({ Text(error, color = ErrorRed, fontSize = 11.sp) }) else null,
            modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PrimaryBlue, unfocusedBorderColor = DividerColor, errorBorderColor = ErrorRed)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownFormField(label: String, placeholder: String, icon: ImageVector, selectedValue: String, options: List<String>, expanded: Boolean, onExpandChange: (Boolean) -> Unit, onOptionSelected: (String) -> Unit, error: String? = null) {
    Column {
        Text(label, fontSize = 12.sp, color = TextGray, fontWeight = FontWeight.Medium, modifier = Modifier.padding(bottom = 4.dp))
        ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = onExpandChange) {
            OutlinedTextField(
                value = selectedValue, onValueChange = {}, readOnly = true,
                placeholder = { Text(placeholder, color = TextGray.copy(0.6f), fontSize = 14.sp) },
                leadingIcon = { Icon(icon, label, tint = if (error != null) ErrorRed else PrimaryBlue, modifier = Modifier.size(20.dp)) },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                isError = error != null,
                supportingText = if (error != null) ({ Text(error, color = ErrorRed, fontSize = 11.sp) }) else null,
                modifier = Modifier.fillMaxWidth().menuAnchor(), shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = PrimaryBlue, unfocusedBorderColor = DividerColor, errorBorderColor = ErrorRed)
            )
            ExposedDropdownMenu(expanded = expanded, onDismissRequest = { onExpandChange(false) }) {
                options.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(option, fontSize = 14.sp, color = TextDark) },
                        onClick = { onOptionSelected(option) },
                        leadingIcon = if (selectedValue == option) ({ Icon(Icons.Default.Check, null, tint = AccentGreen, modifier = Modifier.size(16.dp)) }) else null
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun StudentRegistrationScreenPreview() {
    StudentRegistrationScreen(navController = rememberNavController())
}