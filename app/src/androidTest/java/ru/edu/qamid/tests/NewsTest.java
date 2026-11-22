package ru.edu.qamid.tests;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.ViewMatchers.hasMinimumChildCount;
import static androidx.test.espresso.matcher.ViewMatchers.isRoot;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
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
import ru.edu.qamid.steps.NewsSteps;
import ru.edu.qamid.ui.AppActivity;
import ru.edu.qamid.utils.WaitUtils;

@RunWith(AllureAndroidJUnit4.class)
@LargeTest
@Feature("Новости")
public class NewsTest {

    private ActivityScenario<AppActivity> scenario;
    private NewsSteps newsSteps;

    @Before
    public void setUp() {
        scenario = ActivityScenario.launch(AppActivity.class);
        onView(isRoot()).perform(WaitUtils.waitUntilShown(R.id.enter_button, 10000));
        new LoginPage()
                .enterLogin("login2")
                .enterPassword("password2")
                .tapSignIn();
        onView(isRoot()).perform(WaitUtils.waitUntilShown(R.id.main_menu_image_button, 10000));

        onView(withId(R.id.main_menu_image_button)).perform(click());
        onView(withText("News")).inRoot(isPlatformPopup()).perform(click());
        onView(isRoot()).perform(WaitUtils.waitUntilShown(R.id.news_edit_button, 10000));

        newsSteps = new NewsSteps();
    }

    @After
    public void tearDown() {
        try {
            new MainPage().logout();
        } catch (Exception ignored) {}
        if (scenario != null) scenario.close();
    }

    @Test
    @Story("Создание новости")
    @Severity(SeverityLevel.CRITICAL)
    @Description("TC15: Создание новости с выбором категории, даты, времени и заполнением описания")
    public void tc15_createNews() {
        String uniqueTitle = "Тестовая новость " + System.currentTimeMillis();

        newsSteps
                .openControlPanel()
                .tapAddNews()
                .selectCategory(1)
                .fillTitle(uniqueTitle)
                .pickDateToday()
                .pickTimeNow()
                .fillDescription("Описание тестовой новости")
                .saveNews();

        onView(isRoot()).perform(WaitUtils.waitUntilShown(R.id.news_list_recycler_view, 10000));
        onView(withId(R.id.news_list_recycler_view)).check(matches(hasMinimumChildCount(1)));
    }
}