package com.example.calcplus.ui.calculator

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calcplus.R
import com.example.calcplus.ui.components.AutoFitText
import com.example.calcplus.ui.components.CalcKey
import com.example.calcplus.ui.components.KeyKind
import com.example.calcplus.ui.theme.CalcPlusTheme

data class KeySpec(
    val label: String,
    val kind: KeyKind,
    val poids: Float = 1f,
    @param:DrawableRes val iconRes: Int? = null,
    @param:StringRes val descriptionRes: Int? = null
)

private val clavier: List<List<KeySpec>> = listOf(
    listOf(
        KeySpec("AC", KeyKind.FUNCTION),
        KeySpec(
            "⌫", KeyKind.FUNCTION,
            iconRes = R.drawable.baseline_backspace_24,
            descriptionRes = R.string.touche_effacer
        ),
        KeySpec(
            "H", KeyKind.FUNCTION,
            iconRes = R.drawable.baseline_history_24,
            descriptionRes = R.string.touche_historique
        ),
        KeySpec("÷", KeyKind.OPERATOR)
    ),
    listOf(
        KeySpec("7", KeyKind.DIGIT), KeySpec("8", KeyKind.DIGIT),
        KeySpec("9", KeyKind.DIGIT), KeySpec("×", KeyKind.OPERATOR)
    ),
    listOf(
        KeySpec("4", KeyKind.DIGIT), KeySpec("5", KeyKind.DIGIT),
        KeySpec("6", KeyKind.DIGIT), KeySpec("−", KeyKind.OPERATOR)
    ),
    listOf(
        KeySpec("1", KeyKind.DIGIT), KeySpec("2", KeyKind.DIGIT),
        KeySpec("3", KeyKind.DIGIT), KeySpec("+", KeyKind.OPERATOR)
    ),
    listOf(
        KeySpec("0", KeyKind.DIGIT, poids = 2f), KeySpec(",", KeyKind.DIGIT),
        KeySpec("=", KeyKind.EQUALS)
    )
)

@Composable
fun CalculatorContent(
    expression: String,
    result: String,
    onKeyClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    errorMessage: String? = null
) {
    Column(modifier = modifier.fillMaxSize().padding(bottom = 10.dp)) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(24.dp),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.End
        ) {
            AutoFitText(
                text = expression,
                maxFontSize = 22.sp,
                minFontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End
            )
            AutoFitText(
                text = result,
                maxFontSize = 64.sp,
                minFontSize = 24.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.End
            )
            Text(
                text = errorMessage ?: "",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.heightIn(min = 20.dp)
            )
        }
        for (ligne in clavier) {
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp)) {
                for ((label, kind, poids, iconRes, descriptionRes) in ligne) {
                    CalcKey(
                        label = label,
                        kind = kind,
                        onClick = { onKeyClick(label) },
                        modifier = Modifier.weight(poids).padding(6.dp),
                        iconRes = iconRes,
                        contentDescription = descriptionRes?.let { stringResource(it) }
                    )
                }
            }
        }
    }
}

@Composable
private fun EcranPreview(darkTheme: Boolean, errorMessage: String? = null) {
    CalcPlusTheme(darkTheme = darkTheme) {
        Surface(color = MaterialTheme.colorScheme.background) {
            CalculatorContent(
                expression = "125×4÷8",
                result = "62,5",
                onKeyClick = {},
                errorMessage = errorMessage
            )
        }
    }
}

@Preview(name = "Clair", widthDp = 390, heightDp = 844)
@Composable
private fun CalculatorClairPreview() {
    EcranPreview(darkTheme = false)
}

@Preview(name = "Sombre", widthDp = 390, heightDp = 844)
@Composable
private fun CalculatorSombrePreview() {
    EcranPreview(darkTheme = true)
}

@Preview(name = "Erreur", widthDp = 390, heightDp = 844)
@Composable
private fun CalculatorErreurPreview() {
    EcranPreview(darkTheme = false, errorMessage = "Division par zéro impossible")
}
