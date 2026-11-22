package ru.edu.qamid.pages;

import ru.edu.qamid.R;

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

    public void checkMainScreenDisplayed() {
        checkIsDisplayed(MAIN_MENU_BUTTON);
    }
}