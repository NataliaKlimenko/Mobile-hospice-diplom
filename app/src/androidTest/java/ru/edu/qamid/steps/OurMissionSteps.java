package ru.edu.qamid.steps;
import io.qameta.allure.Step;
import ru.edu.qamid.pages.OurMissionPage;

public class OurMissionSteps {

    private final OurMissionPage ourMissionPage = new OurMissionPage();

    @Step("Открыть раздел 'Наша миссия'")
    public OurMissionSteps openMissionScreen() {
        ourMissionPage.openMissionScreen();
        return this;
    }
    @Step("Проверить, что список цитат отображается")
    public OurMissionSteps checkListDisplayed() {
        ourMissionPage.checkListDisplayed();
        return this;
    }

    @Step("Кликнуть по первой цитате в списке")
    public OurMissionSteps clickFirstQuote() {
        ourMissionPage.clickFirstQuote();
        return this;
    }
}