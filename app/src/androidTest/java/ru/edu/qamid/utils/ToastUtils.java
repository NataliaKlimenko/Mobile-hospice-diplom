package ru.edu.qamid.utils;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.RootMatchers.withDecorView;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.Matchers.not;

import android.app.Activity;
import android.view.View;



public final class ToastUtils {

    private ToastUtils() {}

    public static void checkToast(Activity activity, int stringResId) {
        View decorView = activity.getWindow().getDecorView();
        onView(withText(stringResId))
                .inRoot(withDecorView(not(decorView)))
                .check(matches(isDisplayed()));
    }
}