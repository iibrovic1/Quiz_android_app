package ba.etf.rma26.projekat.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ba.etf.rma26.projekat.ui.screens.FilterScreen
import ba.etf.rma26.projekat.ui.screens.KvizoviScreen
import ba.etf.rma26.projekat.viewmodel.KlasaViewModel
import ba.etf.rma26.projekat.ui.screens.PitanjaScreen
@Composable
fun AppNavigation(viewModel: KlasaViewModel = viewModel()) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "filter"
    ) {

        composable("filter") {
            FilterScreen(navController, viewModel)
        }

        composable("kvizovi") {
            KvizoviScreen(navController, viewModel)
        }

        composable("pitanja/{id}") { backStackEntry ->

            val id =
                backStackEntry.arguments
                    ?.getString("id")
                    ?.toIntOrNull() ?: 0

            PitanjaScreen(
                idKviza = id,
                viewModel = viewModel
            )
        }
    }
}