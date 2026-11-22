package ru.edu.qamid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.contrib.RecyclerViewActions.actionOnItemAtPosition;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import ru.edu.qamid.R;

public class OurMissionPage extends BasePage {

    private static final int OUR_MISSION_BUTTON = R.id.our_mission_image_button;

    private static final int RECYCLER_VIEW = R.id.our_mission_item_list_recycler_view;

    public OurMissionPage openMissionScreen() {
        clickOn(OUR_MISSION_BUTTON);
        return this;
    }
    public OurMissionPage clickFirstQuote() {
        onView(withId(RECYCLER_VIEW)).perform(actionOnItemAtPosition(0, click()));
        return this;
    }
}