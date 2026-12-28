package com.humpbacklab.letsfly

import androidx.appcompat.app.AppCompatDelegate
import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.Espresso.pressBack
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isChecked
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SettingsLanguageTest {
    @Test
    fun languageSelection_updatesSettingsAndControllerAndCanFollowSystem() {
        ActivityScenario.launch(MainActivity::class.java).use {
            val original = AppCompatDelegate.getApplicationLocales()
            try {
                onView(withId(R.id.settingsButton)).perform(click())
                onView(withId(R.id.languageLabel)).perform(click())
                onView(withId(R.id.languageChinese)).perform(click())
                onView(withId(R.id.settingsHeader)).check(matches(withText("设置")))
                onView(withId(R.id.languageChinese)).check(matches(isChecked()))
                pressBack()
                onView(withId(R.id.openSerialButton)).check(matches(withText("连接")))

                onView(withId(R.id.settingsButton)).perform(click())
                onView(withId(R.id.languageLabel)).perform(click())
                onView(withId(R.id.languageChinese)).check(matches(isChecked()))
                onView(withId(R.id.languageEnglish)).perform(click())
                onView(withId(R.id.settingsHeader)).check(matches(withText("Settings")))
                onView(withId(R.id.languageEnglish)).check(matches(isChecked()))
                onView(withId(R.id.languageSystem)).perform(click())
                onView(withId(R.id.languageSystem)).check(matches(isChecked()))
                assertTrue(AppCompatDelegate.getApplicationLocales().isEmpty)
                pressBack()
            } finally {
                InstrumentationRegistry.getInstrumentation().runOnMainSync {
                    AppCompatDelegate.setApplicationLocales(original)
                }
            }
        }
    }
}
