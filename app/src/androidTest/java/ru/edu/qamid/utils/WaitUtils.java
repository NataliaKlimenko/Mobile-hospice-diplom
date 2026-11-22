package ru.edu.qamid.utils;

import static androidx.test.espresso.matcher.ViewMatchers.isRoot;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import android.view.View;

import androidx.test.espresso.PerformException;
import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;
import androidx.test.espresso.util.HumanReadables;
import androidx.test.espresso.util.TreeIterables;

import org.hamcrest.Matcher;

import java.util.concurrent.TimeoutException;

public final class WaitUtils {

    private WaitUtils() {}


    public static ViewAction waitUntilHidden(final int viewId, final long timeoutMillis) {
        return new ViewAction() {
            @Override public Matcher<View> getConstraints() { return isRoot(); }
            @Override public String getDescription() { return "wait until view " + viewId + " is hidden"; }
            @Override public void perform(UiController uiController, View view) {
                uiController.loopMainThreadUntilIdle();
                long end = System.currentTimeMillis() + timeoutMillis;
                Matcher<View> matcher = withId(viewId);
                do {
                    for (View child : TreeIterables.breadthFirstViewTraversal(view)) {
                        if (matcher.matches(child) && !child.isShown()) return;
                    }
                    uiController.loopMainThreadForAtLeast(50);
                } while (System.currentTimeMillis() < end);
                throw new PerformException.Builder()
                        .withActionDescription(getDescription())
                        .withViewDescription(HumanReadables.describe(view))
                        .withCause(new TimeoutException())
                        .build();
            }
        };
    }


    public static ViewAction waitUntilShown(final int viewId, final long timeoutMillis) {
        return new ViewAction() {
            @Override public Matcher<View> getConstraints() { return isRoot(); }
            @Override public String getDescription() { return "wait until view " + viewId + " is shown"; }
            @Override public void perform(UiController uiController, View view) {
                uiController.loopMainThreadUntilIdle();
                long end = System.currentTimeMillis() + timeoutMillis;
                Matcher<View> matcher = withId(viewId);
                do {
                    for (View child : TreeIterables.breadthFirstViewTraversal(view)) {
                        if (matcher.matches(child) && child.isShown()) return;
                    }
                    uiController.loopMainThreadForAtLeast(50);
                } while (System.currentTimeMillis() < end);
                throw new PerformException.Builder()
                        .withActionDescription(getDescription())
                        .withViewDescription(HumanReadables.describe(view))
                        .withCause(new TimeoutException())
                        .build();
            }
        };
    }
}
