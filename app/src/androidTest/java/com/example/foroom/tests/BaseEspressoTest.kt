package com.example.foroom.tests

import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.foroom.presentation.ui.activity.ForoomActivity
import org.junit.Rule
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
open class BaseEspressoTest {

    // Replace with the Activity that shows the chat list
    @get:Rule
    val activityRule = ActivityScenarioRule(ForoomActivity::class.java)
}