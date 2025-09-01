package ru.qwx.drawly.Graphs

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import ru.qwx.drawly.Graphs.Objects.Home
import ru.qwx.drawly.MainActivity
import ru.qwx.drawly.Screens.HomeScreen

@Composable
fun Graph(activity: MainActivity, navHostController: NavHostController) {
    NavHost(
        navHostController,
        startDestination = Home
    ) {
        composable<Home> {
            HomeScreen()
        }
    }
}