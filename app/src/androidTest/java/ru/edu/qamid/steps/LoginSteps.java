package ru.edu.qamid.steps;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.RootMatchers.withDecorView;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isRoot;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.not;
import android.app.Activity;
import android.view.View;
import io.qameta.allure.Step;
import ru.edu.qamid.R;
import ru.edu.qamid.pages.LoginPage;
import ru.edu.qamid.utils.WaitUtils;

public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();
    private final Activity activity;

    public LoginSteps(Activity activity) {
        this.activity = activity;
    }

    @Step("Ввести логин: {login}")
    public LoginSteps enterLogin(String login) {
        loginPage.enterLogin(login);
        return this;
    }

    @Step("Ввести пароль")
    public LoginSteps enterPassword(String password) {
        loginPage.enterPassword(password);
        return this;
    }

    @Step("Нажать SIGN IN")
    public LoginSteps tapSignIn() {
        loginPage.tapSignIn();
        return this;
    }

    @Step("Дождаться окончания загрузки авторизации")
    public LoginSteps waitLoadingFinished() {
        onView(isRoot()).perform(WaitUtils.waitUntilHidden(R.id.enter_button_progress, 5000));
        return this;
    }

    @Step("Проверить, что открыт главный экран")
    public LoginSteps checkMainScreen() {
        loginPage.checkMainScreenDisplayed();
        return this;
    }

    @Step("Проверить, что открыт экран авторизации")
    public LoginSteps checkLoginScreen() {
        loginPage.checkLoginScreenDisplayed();
        return this;
    }

    @Step("Проверить Toast: {text}")
    public LoginSteps checkToast(String text) {
        View decorView = activity.getWindow().getDecorView();
        onView(withText(text))
                .inRoot(withDecorView(not(decorView)))
                .check(matches(isDisplayed()));
        return this;
    }
}