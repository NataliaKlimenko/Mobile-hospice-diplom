package ru.edu.qamid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.replaceText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import androidx.test.espresso.ViewInteraction;

public abstract class BasePage {

    protected ViewInteraction getElement(int viewId) {
        return onView(withId(viewId));
    }

    protected void typeText(int viewId, String text) {
        getElement(viewId).perform(replaceText(text), closeSoftKeyboard());
    }

    protected void clickOn(int viewId) {
        getElement(viewId).perform(click());
    }

    protected void checkIsDisplayed(int viewId) {
        getElement(viewId).check(matches(isDisplayed()));
    }
}