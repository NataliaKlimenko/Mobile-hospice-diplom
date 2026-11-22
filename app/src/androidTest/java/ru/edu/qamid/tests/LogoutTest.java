package ru.edu.qamid.tests;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.isRoot;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import androidx.test.core.app.ActivityScenario;
import androidx.test.filters.LargeTest;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.qameta.allure.android.runners.AllureAndroidJUnit4;
import ru.edu.qamid.R;
import ru.edu.qamid.pages.LoginPage;
import ru.edu.qamid.pages.MainPage;
import ru.edu.qamid.ui.AppActivity;
import ru.edu.qamid.utils.WaitUtils;

@RunWith(AllureAndroidJUnit4.class)
@LargeTest
@Feature("Выход из аккаунта")
public class LogoutTest {

    private ActivityScenario<AppActivity> scenario;
    private MainPage mainPage;

    @Before
    public void setUp() {
        scenario = ActivityScenario.launch(AppActivity.class);
        onView(isRoot()).perform(WaitUtils.waitUntilShown(R.id.enter_button, 10000));

        new LoginPage()
                .enterLogin("login2")
                .enterPassword("password2")
                .tapSignIn();

        onView(isRoot()).perform(WaitUtils.waitUntilShown(R.id.main_menu_image_button, 10000));
        mainPage = new MainPage();
    }

    @After
    public void tearDown() {
        try {
            mainPage.logout();
        } catch (Exception ignored) {}
        if (scenario != null) scenario.close();
    }

    @Test
    @Story("Выход из аккаунта возвращает на экран авторизации")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC20: Проверка выхода из аккаунта через меню профиля")
    public void tc20_logout() {
        mainPage.logout();
        onView(isRoot()).perform(WaitUtils.waitUntilShown(R.id.enter_button, 10000));
        onView(withId(R.id.login_edit_text)).check(matches(isDisplayed()));
        onView(withId(R.id.password_edit_text)).check(matches(isDisplayed()));
    }
}