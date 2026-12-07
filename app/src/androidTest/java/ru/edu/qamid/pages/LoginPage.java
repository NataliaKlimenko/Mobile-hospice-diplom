package ru.edu.qamid.pages;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isRoot;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import ru.edu.qamid.R;
import ru.edu.qamid.utils.WaitUtils;

public class LoginPage extends BasePage {

    private static final int LOGIN_FIELD = R.id.login_edit_text;
    private static final int PASSWORD_FIELD = R.id.password_edit_text;
    private static final int SIGN_IN_BUTTON = R.id.enter_button;
    private static final int MAIN_MENU_BUTTON = R.id.main_menu_image_button;

    public LoginPage enterLogin(String value) {
        typeText(LOGIN_FIELD, value);
        return this;
    }

    public LoginPage enterPassword(String value) {
        typeText(PASSWORD_FIELD, value);
        return this;
    }

    public LoginPage tapSignIn() {
        clickOn(SIGN_IN_BUTTON);
        return this;
    }

    public LoginPage checkLoginScreenDisplayed() {
        onView(withId(LOGIN_FIELD)).check(matches(isDisplayed()));
        onView(withId(PASSWORD_FIELD)).check(matches(isDisplayed()));
        onView(withId(SIGN_IN_BUTTON)).check(matches(isDisplayed()));
        return this;
    }

    public void checkMainScreenDisplayed() {
        onView(isRoot()).perform(WaitUtils.waitUntilShown(MAIN_MENU_BUTTON, 10000));
        checkIsDisplayed(MAIN_MENU_BUTTON);
    }

}