package com.harshvardhan.kotlindemoapp

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import com.harshvardhan.kotlindemoapp.domain.model.DemoItem
import com.harshvardhan.kotlindemoapp.ui.screens.HomeScreen
import com.harshvardhan.kotlindemoapp.ui.viewmodel.HomeUiState
import org.junit.Rule
import org.junit.Test

class HomeScreenTest {
    @get:Rule
    val rule = createComposeRule()

    @Test
    fun showsTitle() {
        rule.setContent {
            HomeScreen(
                state = HomeUiState(items = listOf(DemoItem("1", "Title", "Subtitle"))),
                onRefresh = {},
                onItemClick = {}
            )
        }
        rule.onNodeWithText("Compose Demo").assertExists()
        rule.onNodeWithText("Title").assertExists()
    }
}
