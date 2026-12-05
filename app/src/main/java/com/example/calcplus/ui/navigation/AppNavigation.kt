package com.example.calcplus.ui.navigation


import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.example.calcplus.R
import com.example.calcplus.ui.calculator.CalculatorScreen
import com.example.calcplus.ui.calculator.HistoryScreen
import com.example.calcplus.ui.components.NavItem
import com.example.calcplus.ui.components.PillNavBar
import com.example.calcplus.ui.converter.ConverterScreen

private val onglets = listOf(
    NavItem(CalculatorRoute, R.string.nav_calculatrice, R.drawable.ic_calculate),
    NavItem(ConverterRoute, R.string.nav_convertisseur, R.drawable.ic_currency_exchange)
)

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(CalculatorRoute)
    val ongletActuel =
        backStack.lastOrNull { (it is CalculatorRoute) || (it is ConverterRoute) } ?: CalculatorRoute

    Scaffold(
        modifier = modifier,
        bottomBar = {
            PillNavBar(
                items = onglets,
                selected = ongletActuel,
                onSelect = { route ->
                    if (backStack.lastOrNull() != route) {
                        backStack.clear()
                        backStack.add(route)
                    }
                }
            )
        }
    ) { innerPadding ->
        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            entryProvider = { key ->
                when (key) {
                    is CalculatorRoute -> NavEntry(key) {
                        CalculatorScreen(
                            onOpenHistory = {
                                if (backStack.lastOrNull() != HistoryRoute) backStack.add(HistoryRoute)
                            },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                    is ConverterRoute -> NavEntry(key) {
                        ConverterScreen(modifier = Modifier.padding(innerPadding))
                    }
                    is HistoryRoute -> NavEntry(key) {
                        HistoryScreen(
                            onReuse = { backStack.removeLastOrNull() },
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                    else -> error("Route inconnue : $key")
                }
            }
        )
    }
}