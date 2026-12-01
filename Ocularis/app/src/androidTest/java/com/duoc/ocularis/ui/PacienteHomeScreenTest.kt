package com.duoc.ocularis.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onFirst
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.duoc.ocularis.ui.screens.PacienteHomeScreen
import com.duoc.ocularis.ui.theme.OcularisTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class PacienteHomeScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun pacienteHomeScreen_displaysTitle() {
        composeTestRule.setContent {
            OcularisTheme {
                PacienteHomeScreen()
            }
        }

        composeTestRule.onAllNodesWithText("Portal Paciente").onFirst().assertIsDisplayed()
    }
}
