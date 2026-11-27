package org.example.project

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import org.example.project.presentation.AppNavHost


@Composable
actual fun PrincipalMenu(navController : NavHostController) {
    AppNavHost(navController = rememberNavController())
}