package com.duoc.ocularis.ui

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.duoc.ocularis.ui.screens.AdminDashboardScreen
import com.duoc.ocularis.ui.theme.OcularisTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AdminDashboardScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun adminDashboardScreen_displaysTitle() {
        composeTestRule.setContent {
            OcularisTheme {
                AdminDashboardScreen()
            }
        }

        composeTestRule.onNodeWithText("Ocularis Admin").assertIsDisplayed()
    }
}
