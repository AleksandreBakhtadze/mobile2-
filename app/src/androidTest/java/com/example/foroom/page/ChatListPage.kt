package com.example.foroom.page

import androidx.test.espresso.matcher.ViewMatchers.*
import com.alternator.foroom.R
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.anything

object ChatListPage {

    val searchInput = withId(com.example.design_system.R.id.inputEditText)

    private val chatRowContainer = withId(com.example.design_system.R.id.view)


    val chatRow = { name: String ->
        allOf(
            chatRowContainer,
            hasDescendant(allOf(withId(com.example.design_system.R.id.view4), withText(name)))
        )
    }

    val friendsChatRow = allOf(
        chatRowContainer,
        hasDescendant(allOf(withId(com.example.design_system.R.id.view4), withText("Friends")))
    )
    val headerContactName = allOf(
        withParent(withId(R.id.chatHeaderView)),
        withClassName(org.hamcrest.Matchers.endsWith("TextView")),
        isDisplayed()
    )
}