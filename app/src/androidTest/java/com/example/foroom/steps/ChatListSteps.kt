package com.example.foroom.steps


import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.*
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.foroom.page.ChatListPage

object ChatListSteps {

    fun searchNatia() {
        onView(ChatListPage.searchInput)
            .perform(clearText(), typeText("Natia"), closeSoftKeyboard())
    }

    fun openChatByName(name: String) {
        onView(ChatListPage.chatRow(name)).perform(click())
    }

    fun openFriendsChat() {
        onView(ChatListPage.friendsChatRow).perform(click())
    }

    fun assertChatOpened(expectedName: String) {
        onView(ChatListPage.headerContactName)
            .check(matches(withText(expectedName)))
    }
}