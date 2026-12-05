package com.example.calcplus.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.example.calcplus.ui.calculator.CalculatorContent
import com.example.calcplus.ui.theme.CalcPlusTheme
import org.junit.Rule
import org.junit.Test

class CalculatorUiTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calculatorContent_afficheExpressionEtResultat() {
        composeTestRule.setContent {
            CalcPlusTheme {
                CalculatorContent(
                    expression = "12+3",
                    result = "15",
                    onKeyClick = {}
                )
            }
        }

        composeTestRule.onNodeWithText("12+3").assertIsDisplayed()
        composeTestRule.onNodeWithText("15").assertIsDisplayed()
    }

    @Test
    fun calculatorContent_clicSurTouche_declencheCallback() {
        var toucheCliquee = ""
        composeTestRule.setContent {
            CalcPlusTheme {
                CalculatorContent(
                    expression = "",
                    result = "0",
                    onKeyClick = { toucheCliquee = it }
                )
            }
        }

        composeTestRule.onNodeWithText("7").performClick()
        assert(toucheCliquee == "7")
    }
}
