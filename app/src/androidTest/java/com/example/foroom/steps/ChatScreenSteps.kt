package com.example.foroom.steps


import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.*
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.foroom.page.ChatScreenPage

object ChatScreenSteps {

    fun typeMessage(text: String) {
        onView(ChatScreenPage.messageInput)
            .perform(clearText(), typeText(text), closeSoftKeyboard())
    }

    fun clickSend() {
        onView(ChatScreenPage.sendButton).perform(click())
    }

    fun sendMessage(text: String) {
        typeMessage(text)
        clickSend()
    }

    fun assertSentMessage(text: String) {
        onView(ChatScreenPage.sentMessage(text))
            .check(matches(isDisplayed()))
    }

    fun assertReceivedMessage(text: String) {
        onView(ChatScreenPage.receivedMessage(text))
            .check(matches(isDisplayed()))
    }
}