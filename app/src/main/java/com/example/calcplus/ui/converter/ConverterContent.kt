package com.example.calcplus.ui.converter

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calcplus.R
import com.example.calcplus.logic.Devise
import com.example.calcplus.ui.components.AutoFitText
import com.example.calcplus.ui.components.CurrencyChip
import com.example.calcplus.ui.theme.CalcPlusTheme

@Composable
fun ConverterContent(
    etat: ConverterUiState,
    onEvent: (ConverterEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = stringResource(R.string.convertisseur_titre),
            fontSize = 24.sp,
            fontWeight = FontWeight.SemiBold
        )

        Carte {
            Text(stringResource(R.string.montant), fontSize = 13.sp, color = colors.onSurfaceVariant)
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextField(
                    value = etat.montant,
                    onValueChange = { onEvent(ConverterEvent.MontantModifie(it)) },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    isError = etat.montantInvalide,
                    textStyle = TextStyle(fontSize = 40.sp, fontWeight = FontWeight.SemiBold),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    colors = champTransparent(),
                    supportingText = if (etat.montantInvalide) {
                        { Text(stringResource(R.string.montant_invalide)) }
                    } else null
                )
                Text(
                    text = etat.deviseDepart.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.primary
                )
            }
        }

        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            FilledIconButton(
                onClick = { onEvent(ConverterEvent.Inverser) },
                modifier = Modifier.size(56.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_swap),
                    contentDescription = stringResource(R.string.inverser)
                )
            }
        }

        Carte {
            Text(stringResource(R.string.resultat), fontSize = 13.sp, color = colors.onSurfaceVariant)
            Row(
                modifier = Modifier.padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AutoFitText(
                    text = etat.resultat ?: "—",
                    maxFontSize = 40.sp,
                    minFontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = etat.deviseArrivee.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = colors.primary
                )
            }
        }

        Text(stringResource(R.string.devise), fontSize = 13.sp, color = colors.onSurfaceVariant)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CurrencyChip(
                label = stringResource(R.string.euro),
                selected = etat.devise == Devise.EUR,
                onClick = { onEvent(ConverterEvent.DeviseChoisie(Devise.EUR)) }
            )
            CurrencyChip(
                label = stringResource(R.string.dollar),
                selected = etat.devise == Devise.USD,
                onClick = { onEvent(ConverterEvent.DeviseChoisie(Devise.USD)) }
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = stringResource(R.string.taux_format, etat.devise.name, etat.taux),
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text = stringResource(R.string.taux_note),
            fontSize = 13.sp,
            color = colors.onSurfaceVariant
        )
    }
}

@Composable
private fun Carte(contenu: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.2f))
    ) {
        Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp), content = contenu)
    }
}

@Composable
private fun champTransparent() = TextFieldDefaults.colors(
    focusedContainerColor = Color.Transparent,
    unfocusedContainerColor = Color.Transparent,
    errorContainerColor = Color.Transparent,
    focusedIndicatorColor = Color.Transparent,
    unfocusedIndicatorColor = Color.Transparent,
    errorIndicatorColor = Color.Transparent
)

@Composable
private fun EcranPreview(darkTheme: Boolean) {
    CalcPlusTheme(darkTheme = darkTheme) {
        Surface(color = MaterialTheme.colorScheme.background) {
            ConverterContent(
                etat = ConverterUiState(montant = "100000", resultat = "152,45"),
                onEvent = {}
            )
        }
    }
}

@Preview(name = "Clair", widthDp = 390, heightDp = 844)
@Composable
private fun ConverterClairPreview() {
    EcranPreview(darkTheme = false)
}

@Preview(name = "Sombre", widthDp = 390, heightDp = 844)
@Composable
private fun ConverterSombrePreview() {
    EcranPreview(darkTheme = true)
}