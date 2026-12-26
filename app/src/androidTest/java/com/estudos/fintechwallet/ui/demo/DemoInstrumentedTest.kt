package com.estudos.fintechwallet.ui.demo

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.estudos.fintechwallet.MainActivity
import com.estudos.fintechwallet.R
import org.junit.Rule
import org.junit.Test

class DemoInstrumentedTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun opensDemoScreenAndTogglesExplanation() {
        val activity = composeRule.activity
        val explanation = activity.getString(R.string.demo_explanation)
        val aboutButton = composeRule.onNodeWithText(activity.getString(R.string.demo_about_button))

        composeRule.onNodeWithText("Fintech Wallet").assertIsDisplayed()
        composeRule.onNodeWithText("Ambiente de demonstração").assertIsDisplayed()
        aboutButton.assertIsDisplayed()
        composeRule.onNodeWithText(explanation).assertDoesNotExist()

        aboutButton.performClick()
        composeRule.onNodeWithText(explanation).assertIsDisplayed()

        aboutButton.performClick()
        composeRule.onNodeWithText(explanation).assertDoesNotExist()
    }
}
