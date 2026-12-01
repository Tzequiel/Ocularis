package com.duoc.ocularis.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.duoc.ocularis.ui.screens.HoraMedicaScreen
import com.duoc.ocularis.ui.theme.OcularisTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class HoraMedicaScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun horaMedicaScreen_displaysTitle() {
        composeTestRule.setContent {
            OcularisTheme {
                HoraMedicaScreen()
            }
        }

        composeTestRule.onNodeWithText("Consulta Médica Activa").assertIsDisplayed()
    }
}
