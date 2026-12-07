package ru.edu.qamid.pages;

import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.ViewMatchers.hasMinimumChildCount;
import static androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA;
import static androidx.test.espresso.matcher.ViewMatchers.isRoot;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static org.hamcrest.Matchers.allOf;
import static org.hamcrest.Matchers.anything;
import static ru.edu.qamid.utils.WaitUtils.waitUntilShown;

import ru.edu.qamid.R;

public class NewsPage extends BasePage {

    private static final int EDIT_BUTTON = R.id.news_edit_button;
    private static final int ADD_NEWS_BUTTON = R.id.add_news_image_view;
    private static final int CATEGORY_DROPDOWN_ICON = com.google.android.material.R.id.text_input_end_icon;
    private static final int DATE_FIELD = R.id.news_publish_date_edit_text;
    private static final int TIME_FIELD = R.id.news_publish_time_edit_text;
    private static final int DESCRIPTION_FIELD = R.id.news_description_edit_text;
    private static final int SAVE_BUTTON = R.id.news_save_button;
    private static final int CATEGORY_LAYOUT = R.id.news_category_text_input_layout;
    private static final int TITLE_FIELD = R.id.news_title_edit_text;


    public NewsPage openControlPanel() {
        clickOn(EDIT_BUTTON);
        return this;
    }

    public NewsPage tapAddNews() {
        clickOn(ADD_NEWS_BUTTON);
        return this;
    }

    public NewsPage selectCategory(int index) {
        onView(allOf(
                withId(CATEGORY_DROPDOWN_ICON),
                isDescendantOfA(withId(CATEGORY_LAYOUT))
        )).perform(click());

        onData(anything())
                .inRoot(isPlatformPopup())
                .atPosition(index)
                .perform(click());

        return this;
    }

    public NewsPage pickDateToday() {
        clickOn(DATE_FIELD);
        onView(withId(android.R.id.button1)).perform(scrollTo(), click());
        return this;
    }

    public NewsPage pickTimeNow() {
        clickOn(TIME_FIELD);
        onView(withId(android.R.id.button1)).perform(scrollTo(), click());
        return this;
    }

    public NewsPage fillDescription(String description) {
        typeText(DESCRIPTION_FIELD, description);
        return this;
    }
    public NewsPage fillTitle(String title) {
        typeText(TITLE_FIELD, title);
        return this;
    }
    public void checkNewsListIsNotEmpty() {
        onView(isRoot()).perform(waitUntilShown(R.id.news_list_recycler_view, 10000));
        onView(withId(R.id.news_list_recycler_view))
                .check(matches(hasMinimumChildCount(1)));
    }

    public void saveNews() {
        onView(withId(SAVE_BUTTON)).perform(scrollTo(), click());
    }

}