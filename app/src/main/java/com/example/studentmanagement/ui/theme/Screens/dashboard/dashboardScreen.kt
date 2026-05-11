package com.example.studentmanagement.ui.theme.Screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.studentmanagement.data.StudentViewModel
import com.example.studentmanagement.models.FeeStatus
import com.example.studentmanagement.models.Student
import com.example.studentmanagement.navigation.ROUTE_STUDENT_EDIT
import com.example.studentmanagement.navigation.ROUTE_STUDENT_LIST
import com.example.studentmanagement.navigation.ROUTE_STUDENT_REGISTRATION

// ─── Color Palette ───────────────────────────────────────────────────────────
val PrimaryBlue    = Color(0xFF1565C0)
val LightBlue      = Color(0xFF42A5F5)
val AccentGreen    = Color(0xFF2E7D32)
val AccentOrange   = Color(0xFFE65100)
val BackgroundGray = Color(0xFFF4F6FA)
val CardWhite      = Color(0xFFFFFFFF)
val TextDark       = Color(0xFF1A1A2E)
val TextGray       = Color(0xFF6B7280)
val DividerColor   = Color(0xFFE0E0E0)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: StudentViewModel = viewModel()
) {
    var searchQuery by remember { mutableStateOf("") }
    var studentToDelete by remember { mutableStateOf<Student?>(null) }

    val students = viewModel.students
    val filteredStudents = students.filter {
        it.name.contains(searchQuery, ignoreCase = true) ||
                it.grade.contains(searchQuery, ignoreCase = true) ||
                it.id.contains(searchQuery, ignoreCase = true)
    }

    // Delete Confirmation Dialog
    if (studentToDelete != null) {
        AlertDialog(
            onDismissRequest = { studentToDelete = null },
            title = { Text("Confirm Deletion", fontWeight = FontWeight.Bold) },
            text = { Text("Are you sure you want to delete ${studentToDelete?.name}? This action cannot be undone.") },
            confirmButton = {
                Button(
                    onClick = {
                        studentToDelete?.let { viewModel.deleteStudent(it) }
                        studentToDelete = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) {
                    Text("Delete", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { studentToDelete = null }) {
                    Text("Cancel")
                }
            },
            shape = RoundedCornerShape(20.dp),
            containerColor = Color.White
        )
    }

    Scaffold(
        containerColor = BackgroundGray,
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Student Manager", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.White)
                        Text("Admin Dashboard", fontSize = 12.sp, color = Color.White.copy(alpha = 0.75f))
                    }
                },
                actions = {
                    IconButton(onClick = { /* Handle logout */ }) {
                        Icon(Icons.AutoMirrored.Filled.ExitToApp, contentDescription = "Logout", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PrimaryBlue)
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { navController.navigate(ROUTE_STUDENT_REGISTRATION) },
                containerColor = AccentGreen,
                contentColor = Color.White,
                icon = { Icon(Icons.Default.Add, "Add") },
                text = { Text("Register") }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 8.dp
            ) {
                NavigationBarItem(
                    selected = true,
                    onClick = { },
                    icon = { Icon(Icons.Default.Dashboard, contentDescription = null) },
                    label = { Text("Dashboard") }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = { navController.navigate(ROUTE_STUDENT_LIST) },
                    icon = { Icon(Icons.Default.People, contentDescription = null) },
                    label = { Text("Students") }
                )
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(8.dp))
                WelcomeBanner(navController = navController)
            }

            item {
                SummaryStatsRow(students = students)
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search by name, grade or ID...", color = TextGray) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = PrimaryBlue) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = PrimaryBlue,
                        unfocusedBorderColor = Color.Transparent
                    )
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Recent Registrations", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = TextDark)
                    TextButton(onClick = { navController.navigate(ROUTE_STUDENT_LIST) }) {
                        Text("View All", color = PrimaryBlue, fontWeight = FontWeight.SemiBold)
                    }
                }
            }

            if (filteredStudents.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().padding(vertical = 40.dp), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Default.PersonSearch, contentDescription = null, tint = TextGray.copy(alpha = 0.3f), modifier = Modifier.size(80.dp))
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = if (searchQuery.isBlank()) "No students found.\nStart by registering a new student." else "No results matching \"$searchQuery\"",
                                color = TextGray, fontSize = 15.sp, textAlign = TextAlign.Center
                            )
                        }
                    }
                }
            } else {
                items(filteredStudents.take(5)) { student ->
                    StudentCard(
                        student = student,
                        onEdit = { navController.navigate(ROUTE_STUDENT_EDIT.replace("{studentId}", student.id)) },
                        onDelete = { studentToDelete = student }
                    )
                }
            }
            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}

@Composable
fun WelcomeBanner(navController: NavController) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = PrimaryBlue),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Box(modifier = Modifier.background(Brush.horizontalGradient(listOf(PrimaryBlue, LightBlue)))) {
            Row(modifier = Modifier.fillMaxWidth().padding(24.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Hello Admin! 👋", color = Color.White, fontWeight = FontWeight.ExtraBold, fontSize = 22.sp)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Ready to manage your students today?", color = Color.White.copy(alpha = 0.9f), fontSize = 14.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = { navController.navigate(ROUTE_STUDENT_REGISTRATION) },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.White),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp)
                    ) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = PrimaryBlue, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("New Student", color = PrimaryBlue, fontWeight = FontWeight.Bold)
                    }
                }
                Icon(Icons.Default.School, contentDescription = null, tint = Color.White.copy(alpha = 0.2f), modifier = Modifier.size(70.dp))
            }
        }
    }
}

@Composable
fun SummaryStatsRow(students: List<Student>) {
    val totalStudents = students.size
    val totalFees     = students.sumOf { it.classFee }
    val collectedFees = students.sumOf { it.paidAmount }
    val outstanding   = (totalFees - collectedFees).coerceAtLeast(0.0)

    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        StatCard(label = "Total Students", value = "$totalStudents", icon = Icons.Default.People, color = PrimaryBlue, modifier = Modifier.weight(1f))
        StatCard(label = "Paid Fees", value = "KES ${"%,.0f".format(collectedFees)}", icon = Icons.Default.AccountBalanceWallet, color = AccentGreen, modifier = Modifier.weight(1.2f))
    }
}

@Composable
fun StatCard(label: String, value: String, icon: ImageVector, color: Color, modifier: Modifier = Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = CardWhite), elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(modifier = Modifier.size(36.dp).clip(CircleShape).background(color.copy(alpha = 0.1f)), contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = value, color = TextDark, fontWeight = FontWeight.Bold, fontSize = 16.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(text = label, color = TextGray, fontSize = 12.sp)
        }
    }
}

@Composable
fun StudentCard(student: Student, onEdit: () -> Unit, onDelete: () -> Unit) {
    val (feeLabel, feeColor) = when (student.feeStatus) {
        FeeStatus.PAID    -> "Paid"    to AccentGreen
        FeeStatus.PARTIAL -> "Partial" to AccentOrange
        FeeStatus.UNPAID  -> "Unpaid"  to Color.Red
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(50.dp).clip(CircleShape).background(LightBlue.copy(alpha = 0.2f)), contentAlignment = Alignment.Center) {
                    Text(text = student.name.firstOrNull()?.toString() ?: "?", color = PrimaryBlue, fontWeight = FontWeight.Bold, fontSize = 22.sp)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(text = student.name, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = TextDark)
                    Text(text = "${student.grade} • ID: ${student.id}", color = TextGray, fontSize = 13.sp)
                }
                Surface(color = feeColor.copy(alpha = 0.1f), shape = RoundedCornerShape(12.dp)) {
                    Text(text = feeLabel, color = feeColor, fontWeight = FontWeight.Bold, fontSize = 11.sp, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = DividerColor.copy(alpha = 0.5f))
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Phone, contentDescription = null, tint = TextGray, modifier = Modifier.size(14.dp))
                    Spacer(Modifier.width(6.dp))
                    Text(text = student.phone, color = TextGray, fontSize = 13.sp)
                }
                Row {
                    IconButton(onClick = onEdit, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit", tint = PrimaryBlue, modifier = Modifier.size(18.dp))
                    }
                    IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color.Red, modifier = Modifier.size(18.dp))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DashboardScreenPreview() {
    DashboardScreen(navController = rememberNavController())
}
