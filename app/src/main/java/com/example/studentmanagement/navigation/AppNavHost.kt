package com.example.studentmanagement.navigation


import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.studentmanagement.ui.theme.Screens.dashboard.DashboardScreen
import com.example.studentmanagement.ui.theme.Screens.student.AddStudentScreen




@Composable

fun AppNAvHost(navController: NavHostController = rememberNavController(),
               startDestination:String = ROUTE_DASHBOARD) {
    NavHost(navController = navController, startDestination = startDestination) {
        composable(ROUTE_DASHBOARD) { DashboardScreen(navController = navController) }
        composable(ROUTE_ADD_STUDENT){ AddStudentScreen(navController = navController) }
//        composable(ROUTE_STUDENT_LIST) { studentListScreen(navController=navController) }


    }
}