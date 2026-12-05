package com.example.calcplus.ui.calculator


import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HistoryScreen(
    onReuse: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: CalculatorViewModel = viewModel()
) {
    val etat by viewModel.uiState.collectAsStateWithLifecycle()

    HistoryContent(
        entrees = etat.historique.entrees,
        onReuse = { id ->
            viewModel.onEvent(CalculatorEvent.ReutiliserEntree(id))
            onReuse()
        },
        onDelete = { id -> viewModel.onEvent(CalculatorEvent.SupprimerEntree(id)) },
        onClearAll = { viewModel.onEvent(CalculatorEvent.ViderHistorique) },
        modifier = modifier
    )
}