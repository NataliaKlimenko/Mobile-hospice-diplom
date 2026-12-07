package ru.edu.qamid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import ru.edu.qamid.R;

public class MainPage extends BasePage {

    public MainPage openMainMenu() {
        onView(withId(R.id.main_menu_image_button)).perform(click());
        return this;
    }

    public MainPage openAuthorizationMenu() {
        onView(withId(R.id.authorization_image_button)).perform(click());
        return this;
    }
    public MainPage logout() {
        openAuthorizationMenu();

        onView(withText("Log out"))
                .inRoot(isPlatformPopup())
                .perform(click());

        return this;
    }
    public MainPage openOurMission() {
        onView(withId(R.id.our_mission_image_button)).perform(click());
        return this;
    }

    public MainPage openNewsList() {
        onView(withId(R.id.main_menu_image_button)).perform(click());
        onView(withText("News")).inRoot(isPlatformPopup()).perform(click());
        return this;
    }

}