package br.edu.ifsp.scl.sc3045366.intentscompose.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.edu.ifsp.scl.sc3045366.intentscompose.ui.screens.MainScreen
import br.edu.ifsp.scl.sc3045366.intentscompose.ui.screens.ParameterScreen
import br.edu.ifsp.scl.sc3045366.intentscompose.viewmodel.ParameterViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val viewModel: ParameterViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "main"
    ) {
        composable("main") {
            MainScreen(
                viewModel = viewModel,
                onNavigateToParameter = { navController.navigate("parameter") }
            )
        }
        composable("parameter") {
            ParameterScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
