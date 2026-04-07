package etf.ri.rma.rma26p19593.view

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.*
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import etf.ri.rma.rma26p19593.viewmodel.KlasaViewModel
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import etf.ri.rma.rma26p19593.model.*


@Composable
fun KvizScreen(viewModel: KlasaViewModel) {

    Column {

        UpisNaPredmet(viewModel)

        FilterDropdown(
            selected = viewModel.selectedFilter,
            onSelectedChange = { viewModel.setFilter(it) }
        )

        KvizList(viewModel.kvizovi, viewModel)
    }
}