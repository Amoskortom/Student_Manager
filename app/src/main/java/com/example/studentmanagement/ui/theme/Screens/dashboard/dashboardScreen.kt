package com.example.studentmanagement.ui.theme.Screens.dashboard


import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

// ─── Color Palette ───────────────────────────────────────────────────────────
val PrimaryBlue    = Color(0xFF1565C0)
val LightBlue      = Color(0xFF42A5F5)
val AccentGreen    = Color(0xFF2E7D32)
val AccentOrange   = Color(0xFFE65100)
val AccentPurple   = Color(0xFF6A1B9A)
val BackgroundGray = Color(0xFFF4F6FA)
val CardWhite      = Color(0xFFFFFFFF)
val TextDark       = Color(0xFF1A1A2E)
val TextGray       = Color(0xFF6B7280)
val DividerColor   = Color(0xFFE0E0E0)

// ─── Data Models ─────────────────────────────────────────────────────────────

data class Student(
    val id: String,
    val name: String,
    val grade: String,
    val email: String,
    val phone: String,
    val feeStatus: FeeStatus,
    val classFee: Double,
    val paidAmount: Double,
    val admissionDate: String
)

enum class FeeStatus { PAID, PARTIAL, UNPAID }

// ─── Sample Data ─────────────────────────────────────────────────────────────

val sampleStudents = listOf(
    Student("STU001", "Alice Wanjiru",   "Grade 10", "alice@mail.com",   "+254 712 000 001", FeeStatus.PAID,    45000.0, 45000.0, "Jan 12, 2024"),
    Student("STU002", "Brian Otieno",    "Grade 8",  "brian@mail.com",   "+254 712 000 002", FeeStatus.PARTIAL, 38000.0, 20000.0, "Feb 03, 2024"),
    Student("STU003", "Cynthia Mwangi",  "Grade 11", "cynthia@mail.com", "+254 712 000 003", FeeStatus.UNPAID,  50000.0, 0.0,     "Mar 15, 2024"),
    Student("STU004", "Daniel Kamau",    "Grade 9",  "daniel@mail.com",  "+254 712 000 004", FeeStatus.PAID,    38000.0, 38000.0, "Jan 20, 2024"),
    Student("STU005", "Esther Achieng",  "Grade 12", "esther@mail.com",  "+254 712 000 005", FeeStatus.PARTIAL, 55000.0, 30000.0, "Apr 01, 2024")
)

// ─── Dashboard Screen ─────────────────────────────────────────────────────────

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(navController: NavController) {

    var searchQuery by remember { mutableStateOf("") }
    var selectedTab  by remember { mutableStateOf(0) }           // 0=Home, 1=Students, 2=Fees

    val filteredStudents = sampleStudents.filter {
        it.name.contains(searchQuery, ignoreCase = true) ||
                it.grade.contains(searchQuery, ignoreCase = true) ||
                it.id.contains(searchQuery, ignoreCase = true)
    }

    Scaffold(
        containerColor = BackgroundGray,

        // ── Top Bar ──────────────────────────────────────────────────────────
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            text = "Student Manager",
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            color = Color.White
                        )
                        Text(
                            text = "Admin Dashboard",
                            fontSize = 12.sp,
                            color = Color.White.copy(alpha = 0.75f)
                        )
                    }
                },
                navigationIcon = {
                    Icon(
                        imageVector = Icons.Default.AccountCircle,
                        contentDescription = "Admin",
                        tint = Color.White,
                        modifier = Modifier
                            .padding(start = 8.dp)
                            .size(36.dp)
                    )
                },
                actions = {
                    IconButton(onClick = { /* TODO: logout */ }) {
                        Icon(
                            imageVector = Icons.Default.ExitToApp,
                            contentDescription = "Logout",
                            tint = Color.White
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PrimaryBlue)
            )
        },

        // ── FAB ──────────────────────────────────────────────────────────────
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* TODO: navigate to add student */ },
                containerColor = AccentGreen,
                contentColor = Color.White,
                shape = CircleShape
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Student")
            }
        },

        // ── Bottom Navigation Bar ─────────────────────────────────────────────
        bottomBar = {
            BottomNavBar(selectedTab = selectedTab, onTabSelected = { selectedTab = it })
        }

    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // ── Welcome Banner ────────────────────────────────────────────────
            item {
                Spacer(modifier = Modifier.height(8.dp))
                WelcomeBanner()
            }

            // ── Summary Stats ─────────────────────────────────────────────────
            item { SummaryStatsRow() }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search student name, grade or ID…", color = TextGray) },
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = "Search", tint = PrimaryBlue)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    singleLine = true
                )
            }

            // ── Section Header ────────────────────────────────────────────────
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "All Students (${filteredStudents.size})",
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp,
                        color = TextDark
                    )
                    Text(
                        text = "View All",
                        color = PrimaryBlue,
                        fontSize = 13.sp,
                        modifier = Modifier.clickable { /* TODO */ }
                    )
                }
            }

            // ── Student Cards ─────────────────────────────────────────────────
            items(filteredStudents) { student ->
                StudentCard(student = student)
            }

            item { Spacer(modifier = Modifier.height(80.dp)) }
        }
    }
}

// ─── Welcome Banner ───────────────────────────────────────────────────────────

@Composable
fun WelcomeBanner() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = PrimaryBlue),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Welcome Back, Admin 👋",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Manage students, fees & records easily.",
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 13.sp
                )
            }
            Icon(
                imageVector = Icons.Default.AccountCircle,
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.4f),
                modifier = Modifier.size(56.dp)
            )
        }
    }
}

// ─── Summary Stats Row ────────────────────────────────────────────────────────

@Composable
fun SummaryStatsRow() {
    val totalStudents = sampleStudents.size
    val totalFees     = sampleStudents.sumOf { it.classFee }
    val collectedFees = sampleStudents.sumOf { it.paidAmount }
    val outstanding   = totalFees - collectedFees

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        StatCard(
            label     = "Students",
            value     = "$totalStudents",
            color     = PrimaryBlue,
            modifier  = Modifier.weight(1f)
        )
        StatCard(
            label     = "Collected",
            value     = "KES ${"%,.0f".format(collectedFees)}",
            color     = AccentGreen,
            modifier  = Modifier.weight(1f)
        )
        StatCard(
            label     = "Balance",
            value     = "KES ${"%,.0f".format(outstanding)}",
            color     = AccentOrange,
            modifier  = Modifier.weight(1f)
        )
    }
}

@Composable
fun StatCard(label: String, value: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier  = modifier,
        shape     = RoundedCornerShape(14.dp),
        colors    = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier            = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = label, color = Color.White.copy(alpha = 0.85f), fontSize = 11.sp)
        }
    }
}

// ─── Student Card ─────────────────────────────────────────────────────────────

@Composable
fun StudentCard(student: Student) {

    val (feeLabel, feeColor) = when (student.feeStatus) {
        FeeStatus.PAID    -> "Paid"    to AccentGreen
        FeeStatus.PARTIAL -> "Partial" to AccentOrange
        FeeStatus.UNPAID  -> "Unpaid"  to Color.Red
    }

    val balance = student.classFee - student.paidAmount

    Card(
        modifier  = Modifier.fillMaxWidth(),
        shape     = RoundedCornerShape(16.dp),
        colors    = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // ── Header Row ────────────────────────────────────────────────────
            Row(
                modifier            = Modifier.fillMaxWidth(),
                verticalAlignment   = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {

                    // Avatar circle
                    Box(
                        modifier            = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(LightBlue),
                        contentAlignment    = Alignment.Center
                    ) {
                        Text(
                            text       = student.name.first().toString(),
                            color      = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize   = 20.sp
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Text(
                            text       = student.name,
                            fontWeight = FontWeight.SemiBold,
                            fontSize   = 15.sp,
                            color      = TextDark
                        )
                        Text(
                            text  = "${student.id}  •  ${student.grade}",
                            color = TextGray,
                            fontSize = 12.sp
                        )
                    }
                }

                // Fee status badge
                Box(
                    modifier         = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(feeColor.copy(alpha = 0.15f))
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(text = feeLabel, color = feeColor, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            Divider(color = DividerColor)
            Spacer(modifier = Modifier.height(10.dp))

            // ── Detail Grid ───────────────────────────────────────────────────
            Row(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    DetailItem(icon = Icons.Default.Email,    label = "Email",       value = student.email)
                    DetailItem(icon = Icons.Default.Phone,    label = "Phone",       value = student.phone)
                    DetailItem(icon = Icons.Default.DateRange, label = "Admitted",   value = student.admissionDate)
                }
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    DetailItem(icon = Icons.Default.List,   label = "Class Fee",   value = "KES ${"%,.0f".format(student.classFee)}")
                    DetailItem(icon = Icons.Default.ArrowBack, label = "Paid",     value = "KES ${"%,.0f".format(student.paidAmount)}")
                    DetailItem(icon = Icons.Default.ArrowBack, label = "Balance",  value = "KES ${"%,.0f".format(balance)}", valueColor = if (balance > 0) AccentOrange else AccentGreen)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ── Action Buttons ────────────────────────────────────────────────
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick  = { /* TODO: view full profile */ },
                    modifier = Modifier.weight(1f),
                    colors   = ButtonDefaults.buttonColors(containerColor = PrimaryBlue),
                    shape    = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Profile", fontSize = 13.sp)
                }
                Button(
                    onClick  = { /* TODO: record payment */ },
                    modifier = Modifier.weight(1f),
                    colors   = ButtonDefaults.buttonColors(containerColor = AccentGreen),
                    shape    = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Pay Fee", fontSize = 13.sp)
                }
            }
        }
    }
}

// ─── Detail Item ──────────────────────────────────────────────────────────────

@Composable
fun DetailItem(
    icon       : ImageVector,
    label      : String,
    value      : String,
    valueColor : Color = TextDark
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(
            imageVector     = icon,
            contentDescription = label,
            tint            = PrimaryBlue,
            modifier        = Modifier.size(14.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Column {
            Text(text = label, color = TextGray, fontSize = 10.sp)
            Text(text = value, color = valueColor, fontSize = 12.sp, fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
    }
}

// ─── Bottom Navigation Bar ────────────────────────────────────────────────────

@Composable
fun BottomNavBar(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    Card(
        shape     = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        colors    = CardDefaults.cardColors(containerColor = CardWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
    ) {
        Row(
            modifier              = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment     = Alignment.CenterVertically
        ) {
            BottomNavItem(icon = Icons.Default.Home,   label = "Home",     selected = selectedTab == 0, onClick = { onTabSelected(0) })
            BottomNavItem(icon = Icons.Default.Person, label = "Students", selected = selectedTab == 1, onClick = { onTabSelected(1) })
            BottomNavItem(icon = Icons.Default.List,   label = "Fees",     selected = selectedTab == 2, onClick = { onTabSelected(2) })
        }
    }
}

@Composable
fun BottomNavItem(icon: ImageVector, label: String, selected: Boolean, onClick: () -> Unit) {
    val tint = if (selected) PrimaryBlue else TextGray
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier            = Modifier.clickable { onClick() }.padding(horizontal = 16.dp)
    ) {
        Icon(imageVector = icon, contentDescription = label, tint = tint, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.height(2.dp))
        Text(text = label, color = tint, fontSize = 11.sp, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)
    }
}

// ─── Preview ─────────────────────────────────────────────────────────────────

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DashboardScreenPreview() {
    DashboardScreen(navController = rememberNavController())
}