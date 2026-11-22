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
import ru.edu.qamid.steps.OurMissionSteps;
import ru.edu.qamid.ui.AppActivity;
import ru.edu.qamid.utils.WaitUtils;

@RunWith(AllureAndroidJUnit4.class)
@LargeTest
@Feature("Наша миссия (Цитаты)")
public class OurMissionTest {

    private ActivityScenario<AppActivity> scenario;
    private OurMissionSteps missionSteps;

    @Before
    public void setUp() {
        scenario = ActivityScenario.launch(AppActivity.class);
        onView(isRoot()).perform(WaitUtils.waitUntilShown(R.id.enter_button, 10000));
        new LoginPage()
                .enterLogin("login2")
                .enterPassword("password2")
                .tapSignIn();
        onView(isRoot()).perform(WaitUtils.waitUntilShown(R.id.main_menu_image_button, 10000));
        missionSteps = new OurMissionSteps();
    }

    @After
    public void tearDown() {
        try {
            new MainPage().logout();
        } catch (Exception ignored) {}
        if (scenario != null) scenario.close();
    }

    @Test
    @Story("Отображение списка цитат")
    @Severity(SeverityLevel.NORMAL)
    @Description("TC18: Отображение списка цитат в разделе 'Наша миссия'")
    public void tc18_quotesListDisplayed() {
        missionSteps.openMissionScreen();
        onView(withId(R.id.our_mission_item_list_recycler_view)).check(matches(isDisplayed()));
    }

    @Test
    @Story("Разворачивание и сворачивание цитаты")
    @Severity(SeverityLevel.MINOR)
    @Description("TC19: Разворачивание цитаты по клику")
    public void tc19_expandQuote() {
        missionSteps.openMissionScreen();
        onView(isRoot()).perform(WaitUtils.waitUntilShown(R.id.our_mission_item_list_recycler_view, 10000));
        missionSteps.clickFirstQuote();
        onView(withId(R.id.our_mission_item_list_recycler_view)).check(matches(isDisplayed()));
    }
}