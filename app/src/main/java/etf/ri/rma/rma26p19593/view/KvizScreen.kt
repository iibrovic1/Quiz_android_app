package etf.ri.rma.rma26p19593.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import etf.ri.rma.rma26p19593.viewmodel.KlasaViewModel

@Composable
fun KvizScreen(viewModel: KlasaViewModel) {

    Column(modifier = Modifier.fillMaxSize()) {

        FilterDropdown(
            selected = viewModel.selectedFilter,
            onSelectedChange = { viewModel.setFilter(it) }
        )

        KvizList(kvizovi = viewModel.kvizovi)
    }
}