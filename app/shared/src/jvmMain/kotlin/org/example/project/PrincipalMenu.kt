package org.example.project

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import org.example.project.presentation.AppNavHost

@Composable
actual fun PrincipalMenu(navController : NavHostController) {
    Row{
        Column {
            Card {
                Text("Es el menu")
            }
            Button(onClick = { navController.navigate("EmptyView") }) {
                Text("Go to EmptyView")
            }
            Button(onClick = { navController.navigate("ShowView") }) {
                Text("Go to ShowView")
            }
        }
    }
    AppNavHost(navController = rememberNavController())
}