package com.example.calcplus.ui.converter


import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ConverterScreen(
    modifier: Modifier = Modifier,
    viewModel: ConverterViewModel = viewModel()
) {
    val etat by viewModel.uiState.collectAsStateWithLifecycle()

    ConverterContent(
        etat = etat,
        onEvent = viewModel::onEvent,
        modifier = modifier
    )
}