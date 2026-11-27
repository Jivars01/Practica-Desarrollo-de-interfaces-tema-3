package org.example.project.presentation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import org.example.project.presentation.views.EmptyView
import org.example.project.presentation.views.ShowView

@Composable
fun AppNavHost(
    navController: NavHostController,
) {
    NavHost(
        navController = navController,
        startDestination = "showView"
    ) {
        /*
        //Destino 1: Inicio (Flujo en Pila hacia Detalle)
        composable("primera-ruta") {
            //Funcion que llama a una vista
            Text(text = "Primera-ruta")
        }

        */

        //Destino 1: Inicio (Flujo en Pila hacia Detalle)
        composable("showView") {
            ShowView(gotoEmptyView = { navController.navigate("EmptyView")})
        }

        composable("EmptyView") {
            EmptyView()
        }

        //Destino 2: Inicio (Flujo en Pila hacia Detalle)
        composable("segunda-ruta") {
            //Funcion que llama a una vista
            Text(text = "Primera Ruta")
        }

    }
}