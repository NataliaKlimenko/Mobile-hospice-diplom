package ru.edu.qamid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.contrib.RecyclerViewActions.actionOnItemAtPosition;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isRoot;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import static ru.edu.qamid.utils.WaitUtils.waitUntilShown;

import ru.edu.qamid.R;

public class OurMissionPage extends BasePage {

    private static final int OUR_MISSION_BUTTON = R.id.our_mission_image_button;

    private static final int RECYCLER_VIEW = R.id.our_mission_item_list_recycler_view;

    public OurMissionPage openMissionScreen() {
        clickOn(OUR_MISSION_BUTTON);
        return this;
    }
    public OurMissionPage checkListDisplayed() {
        onView(isRoot()).perform(waitUntilShown(RECYCLER_VIEW, 10000));
        onView(withId(RECYCLER_VIEW)).check(matches(isDisplayed()));
        return this;
    }
    public OurMissionPage clickFirstQuote() {
        onView(withId(RECYCLER_VIEW)).perform(actionOnItemAtPosition(0, click()));
        return this;
    }
}