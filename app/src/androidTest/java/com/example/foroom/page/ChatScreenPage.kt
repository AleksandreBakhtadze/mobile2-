package com.example.foroom.page


import androidx.test.espresso.matcher.ViewMatchers.*
import com.alternator.foroom.R
import org.hamcrest.Matchers.allOf

object ChatScreenPage {

    val messageInput = withId(R.id.messageInput)

    val sendButton = withId(R.id.sendMessageButton)

    private val bubbleRoot = withId(com.example.design_system.R.id.contentLinearLayout)

    val sentMessage = { text: String ->
        allOf(
            bubbleRoot,
            hasDescendant(allOf(withId(com.example.design_system.R.id.messageTextView), withText(text))),
            not(hasDescendant(withId(R.id.userImageView)))
        )
    }

    val receivedMessage = { text: String ->
        allOf(
            bubbleRoot,
            hasDescendant(allOf(withId(com.example.design_system.R.id.messageTextView), withText(text))),
            hasDescendant(withId(R.id.userImageView))
        )
    }
}