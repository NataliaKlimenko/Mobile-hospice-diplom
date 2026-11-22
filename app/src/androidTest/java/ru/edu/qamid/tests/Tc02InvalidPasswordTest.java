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
@Feature("Авторизация")
public class Tc02InvalidPasswordTest {

    private ActivityScenario<AppActivity> scenario;

    @Before
    public void setUp() {
        scenario = ActivityScenario.launch(AppActivity.class);
        onView(isRoot()).perform(WaitUtils.waitUntilShown(R.id.enter_button, 10000));
    }

    @After
    public void tearDown() {
        try {
            new MainPage().logout();
        } catch (Exception ignored) {}
        if (scenario != null) scenario.close();
    }

    @Test
    @Story("Негативный сценарий: неверный пароль")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC02: Вход с неверным паролем не выполняется, остаемся на экране авторизации")
    public void tc02_invalidPasswordLogin() {
        new LoginPage()
                .enterLogin("login2")
                .enterPassword("qwertyuiop[")
                .tapSignIn();

        // Проверяем, что мы остались на экране авторизации (поля видны)
        onView(withId(R.id.login_edit_text)).check(matches(isDisplayed()));
    }
}