package com.example.foroom.tests

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.foroom.data.Constants
import org.junit.Test
import com.example.foroom.steps.ChatListSteps
import com.example.foroom.steps.ChatScreenSteps
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ConversationTests : BaseEspressoTest() {

    @Test
    fun test1_SendDrinkInvitationToNatia() {
        ChatListSteps.searchNatia()
        ChatListSteps.openChatByName(Constants.CONTACT_NATIA)
        ChatListSteps.assertChatOpened(Constants.CONTACT_NATIA)

        ChatScreenSteps.sendMessage(Constants.MSG_DRINK_INVITATION)
        ChatScreenSteps.assertSentMessage(Constants.MSG_DRINK_INVITATION)
    }

    @Test
    fun test2_AskAboutAutomationAcademy() {
        ChatListSteps.openChatByName(Constants.CONTACT_NATIA)
        ChatListSteps.assertChatOpened(Constants.CONTACT_NATIA)

        ChatScreenSteps.sendMessage(Constants.MSG_ASK_ABOUT_MODULE)
        ChatScreenSteps.assertSentMessage(Constants.MSG_ASK_ABOUT_MODULE)
    }

    @Test
    fun test3_TwoUsers_ExchangeGreeting() {
        ChatListSteps.openFriendsChat()
        ChatListSteps.assertChatOpened(Constants.CONTACT_FRIENDS)

        ChatScreenSteps.sendMessage(Constants.MSG_USER_1_GREETING)
        ChatScreenSteps.assertSentMessage(Constants.MSG_USER_1_GREETING)

        ChatListSteps.openFriendsChat()
        ChatListSteps.assertChatOpened(Constants.CONTACT_FRIENDS)

        ChatScreenSteps.assertReceivedMessage(Constants.MSG_USER_1_GREETING)
        ChatScreenSteps.sendMessage(Constants.MSG_USER_2_REPLY)
        ChatScreenSteps.assertSentMessage(Constants.MSG_USER_2_REPLY)
    }
}