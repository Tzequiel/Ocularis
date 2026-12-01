package com.duoc.ocularis.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.duoc.ocularis.ui.screens.GestionUsuariosScreen
import com.duoc.ocularis.ui.theme.OcularisTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GestionUsuariosScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun gestionUsuariosScreen_displaysTitle() {
        composeTestRule.setContent {
            OcularisTheme {
                GestionUsuariosScreen()
            }
        }

        composeTestRule.onNodeWithText("Gestión de Usuarios").assertIsDisplayed()
    }
}
