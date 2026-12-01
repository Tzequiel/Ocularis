package com.duoc.ocularis.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.duoc.ocularis.ui.screens.HistorialScreen
import com.duoc.ocularis.ui.theme.OcularisTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HistorialScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun historialScreen_displaysTitle() {
        composeTestRule.setContent {
            OcularisTheme {
                HistorialScreen()
            }
        }

        composeTestRule.onNodeWithText("Directorio de Pacientes").assertIsDisplayed()
    }
}
