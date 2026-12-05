package com.example.calcplus.ui.calculator

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calcplus.R
import com.example.calcplus.logic.EntreeHistorique
import com.example.calcplus.logic.formater
import com.example.calcplus.ui.theme.CalcPlusTheme
import java.math.BigDecimal

@Composable
fun HistoryContent(
    entrees: List<EntreeHistorique>,
    onReuse: (Long) -> Unit,
    onDelete: (Long) -> Unit,
    onClearAll: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 24.dp, end = 12.dp, top = 24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.historique_titre),
                modifier = Modifier.weight(1f),
                fontSize = 24.sp,
                fontWeight = FontWeight.SemiBold
            )
            if (entrees.isNotEmpty()) {
                TextButton(onClick = onClearAll) {
                    Text(text = stringResource(R.string.historique_tout_effacer), color = colors.error)
                }
            }
        }

        if (entrees.isEmpty()) {
            Text(
                text = stringResource(R.string.historique_vide),
                modifier = Modifier.fillMaxWidth().padding(24.dp),
                color = colors.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(items = entrees.asReversed(), key = { it.id }) { entree ->
                    LigneHistorique(entree = entree, onReuse = onReuse, onDelete = onDelete)
                }
            }
            Text(
                text = stringResource(R.string.historique_astuce),
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                fontSize = 13.sp,
                color = colors.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun LigneHistorique(
    entree: EntreeHistorique,
    onReuse: (Long) -> Unit,
    onDelete: (Long) -> Unit
) {
    val colors = MaterialTheme.colorScheme

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        color = colors.surface
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .clickable { onReuse(entree.id) }
                    .padding(start = 16.dp, top = 12.dp, bottom = 12.dp)
            ) {
                Text(text = entree.expression, fontSize = 13.sp, color = colors.onSurfaceVariant)
                Text(
                    text = "= ${formater(entree.resultat)}",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }
            IconButton(onClick = { onDelete(entree.id) }) {
                Icon(
                    painter = painterResource(R.drawable.ic_close),
                    contentDescription = stringResource(R.string.historique_supprimer),
                    tint = colors.onSurfaceVariant
                )
            }
        }
    }
}

private val exemple = listOf(
    EntreeHistorique(1, "12+3×4", BigDecimal("24")),
    EntreeHistorique(2, "125×4÷8", BigDecimal("62.5")),
    EntreeHistorique(3, "2+3×4−6÷2", BigDecimal("11"))
)

@Composable
private fun HistoriquePreview(darkTheme: Boolean, entrees: List<EntreeHistorique>) {
    CalcPlusTheme(darkTheme = darkTheme) {
        Surface(color = MaterialTheme.colorScheme.background) {
            HistoryContent(entrees, onReuse = {}, onDelete = {}, onClearAll = {})
        }
    }
}

@Preview(name = "Clair", widthDp = 390, heightDp = 844)
@Composable
private fun HistoriqueClairPreview() {
    HistoriquePreview(darkTheme = false, entrees = exemple)
}

@Preview(name = "Sombre", widthDp = 390, heightDp = 844)
@Composable
private fun HistoriqueSombrePreview() {
    HistoriquePreview(darkTheme = true, entrees = exemple)
}

@Preview(name = "Vide", widthDp = 390, heightDp = 844)
@Composable
private fun HistoriqueVidePreview() {
    HistoriquePreview(darkTheme = false, entrees = emptyList())
}