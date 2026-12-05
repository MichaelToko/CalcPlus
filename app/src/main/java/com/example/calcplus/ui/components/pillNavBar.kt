package com.example.calcplus.ui.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.NavKey
import com.example.calcplus.R
import com.example.calcplus.ui.navigation.CalculatorRoute
import com.example.calcplus.ui.navigation.ConverterRoute
import com.example.calcplus.ui.theme.CalcPlusTheme


data class NavItem(
    val route: NavKey,
    @param:StringRes val labelRes: Int,
    @param:DrawableRes val iconRes: Int
)

@Composable
fun PillNavBar(
    items: List<NavItem>,
    selected: NavKey,
    onSelect: (NavKey) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme

    Surface(
        modifier = modifier.fillMaxWidth().padding(16.dp),
        shape = RoundedCornerShape(28.dp),
        color = colors.surface,
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier.height(72.dp).padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            for ((route, labelRes, iconRes) in items) {
                val label = stringResource(labelRes)
                if (route == selected) {
                    Row(
                        modifier = Modifier
                            .height(48.dp)
                            .clip(RoundedCornerShape(24.dp))
                            .background(colors.primaryContainer)
                            .clickable { onSelect(route) }
                            .padding(horizontal = 20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            painter = painterResource(iconRes),
                            contentDescription = null,
                            tint = colors.onPrimaryContainer
                        )
                        Text(text = label, color = colors.onPrimaryContainer, fontWeight = FontWeight.SemiBold)
                    }
                } else {
                    IconButton(onClick = { onSelect(route) }, modifier = Modifier.size(48.dp)) {
                        Icon(
                            painter = painterResource(iconRes),
                            contentDescription = label,
                            tint = colors.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

private val itemsApercu = listOf(
    NavItem(CalculatorRoute, R.string.nav_calculatrice, R.drawable.ic_calculate),
    NavItem(ConverterRoute, R.string.nav_convertisseur, R.drawable.ic_currency_exchange)
)

@Composable
private fun BarreApercu(darkTheme: Boolean) {
    CalcPlusTheme(darkTheme = darkTheme) {
        Surface(color = MaterialTheme.colorScheme.background) {
            PillNavBar(items = itemsApercu, selected = CalculatorRoute, onSelect = {})
        }
    }
}

@Preview(name = "Clair", widthDp = 390)
@Composable
private fun BarreClairPreview() {
    BarreApercu(darkTheme = false)
}

@Preview(name = "Sombre", widthDp = 390)
@Composable
private fun BarreSombrePreview() {
    BarreApercu(darkTheme = true)
}