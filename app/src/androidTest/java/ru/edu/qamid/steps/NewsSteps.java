package ru.edu.qamid.steps;
import io.qameta.allure.Step;
import ru.edu.qamid.pages.NewsPage;

public class NewsSteps {

    private final NewsPage newsPage = new NewsPage();

    @Step("Открыть панель управления новостями")
    public NewsSteps openControlPanel() {
        newsPage.openControlPanel();
        return this;
    }

    @Step("Нажать кнопку добавления новости")
    public NewsSteps tapAddNews() {
        newsPage.tapAddNews();
        return this;
    }

    @Step("Выбрать категорию (индекс: {index})")
    public NewsSteps selectCategory(int index) {
        newsPage.selectCategory(index);
        return this;
    }
    @Step("Проверить, что список новостей не пуст")
    public void checkNewsListIsNotEmpty() {
        newsPage.checkNewsListIsNotEmpty();
    }

    @Step("Выбрать дату публикации (сегодня)")
    public NewsSteps pickDateToday() {
        newsPage.pickDateToday();
        return this;
    }

    @Step("Выбрать время публикации (сейчас)")
    public NewsSteps pickTimeNow() {
        newsPage.pickTimeNow();
        return this;
    }

    @Step("Заполнить описание: {description}")
    public NewsSteps fillDescription(String description) {
        newsPage.fillDescription(description);
        return this;
    }

    @Step("Сохранить новость")
    public void saveNews() {
        newsPage.saveNews();
    }
    @Step("Заполнить заголовок: {title}")
    public NewsSteps fillTitle(String title) {
        newsPage.fillTitle(title);
        return this;
    }

}