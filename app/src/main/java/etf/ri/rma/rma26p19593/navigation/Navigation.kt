package etf.ri.rma.rma26p19593.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import etf.ri.rma.rma26p19593.ui.screens.FilterScreen
import etf.ri.rma.rma26p19593.ui.screens.KvizoviScreen
import etf.ri.rma.rma26p19593.viewmodel.KlasaViewModel
import etf.ri.rma.rma26p19593.ui.screens.PitanjaScreen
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