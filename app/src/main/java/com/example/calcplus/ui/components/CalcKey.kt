package com.example.calcplus.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material3.Icon
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calcplus.ui.theme.CalcPlusTheme

enum class KeyKind { DIGIT, FUNCTION, OPERATOR, EQUALS }

@Composable
fun CalcKey(
    label: String,
    kind: KeyKind,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    @DrawableRes iconRes: Int? = null,
    contentDescription: String? = null
) {
    val colors = MaterialTheme.colorScheme

    val fond = when (kind) {
        KeyKind.DIGIT -> colors.surface
        KeyKind.FUNCTION -> colors.primaryContainer
        KeyKind.OPERATOR -> colors.secondary
        KeyKind.EQUALS -> colors.primary
    }
    val texte = when (kind) {
        KeyKind.DIGIT -> colors.onSurface
        KeyKind.FUNCTION -> colors.onPrimaryContainer
        KeyKind.OPERATOR -> colors.onSecondary
        KeyKind.EQUALS -> colors.onPrimary
    }

    Button(
        onClick = onClick,
        modifier = modifier.height(72.dp),
        shape = RoundedCornerShape(26.dp),
        contentPadding = PaddingValues(0.dp),
        colors = ButtonDefaults.buttonColors(containerColor = fond, contentColor = texte)
    ) {
        if (iconRes != null) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = contentDescription,
                modifier = Modifier.size(28.dp)
            )
        } else {
            Text(text = label, fontSize = 26.sp)
        }
    }
}

@Composable
private fun TouchesPreview(darkTheme: Boolean) {
    CalcPlusTheme(darkTheme = darkTheme) {
        Surface(color = MaterialTheme.colorScheme.background) {
            Row(
                modifier = Modifier.padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                CalcKey("7", KeyKind.DIGIT, onClick = {}, modifier = Modifier.width(80.dp))
                CalcKey("AC", KeyKind.FUNCTION, onClick = {}, modifier = Modifier.width(80.dp))
                CalcKey("÷", KeyKind.OPERATOR, onClick = {}, modifier = Modifier.width(80.dp))
                CalcKey("=", KeyKind.EQUALS, onClick = {}, modifier = Modifier.width(80.dp))
            }
        }
    }
}

@Preview(name = "Clair")
@Composable
private fun CalcKeyClairPreview() {
    TouchesPreview(darkTheme = false)
}

@Preview(name = "Sombre")
@Composable
private fun CalcKeySombrePreview() {
    TouchesPreview(darkTheme = true)
}