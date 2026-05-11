package com.example.studentmanagement.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.studentmanagement.data.StudentViewModel
import com.example.studentmanagement.ui.theme.Screens.dashboard.DashboardScreen
import com.example.studentmanagement.ui.theme.Screens.registration.StudentRegistrationScreen
import com.example.studentmanagement.ui.theme.Screens.student.AddStudentScreen
import com.example.studentmanagement.ui.theme.Screens.student.EditStudentScreen
import com.example.studentmanagement.ui.theme.Screens.student.StudentListScreen

@Composable
fun AppNAvHost(
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_DASHBOARD
) {
    val viewModel: StudentViewModel = viewModel()
    NavHost(navController = navController, startDestination = startDestination) {
        composable(ROUTE_DASHBOARD) { DashboardScreen(navController = navController, viewModel = viewModel) }
        composable(ROUTE_STUDENT_LIST) { StudentListScreen(navController = navController, viewModel = viewModel) }
        composable(ROUTE_STUDENT_REGISTRATION) { StudentRegistrationScreen(navController = navController, viewModel = viewModel) }
        composable(ROUTE_STUDENT_EDIT) { backStackEntry ->
            val studentId = backStackEntry.arguments?.getString("studentId") ?: ""
            EditStudentScreen(studentId = studentId, navController = navController, viewModel = viewModel)
        }
        composable(ROUTE_ADD_STUDENT) { AddStudentScreen(navController = navController) }
    }
}
