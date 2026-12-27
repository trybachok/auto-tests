package tests.web;

import config.Config;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.web.ArticlePage;
import pages.web.HomePage;
import pages.web.SearchResultsPage;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;

public class SearchTest extends BaseWebTest {

    @DataProvider
    public Object[][] existingArticles() {
        return new Object[][]{
            {"Марс", "/wiki/Марс", "Марс"},
            {"Венера", "/wiki/Венера", "Венера"},
            {"Юпитер", "/wiki/Юпитер", "Юпитер"}
        };
    }

    @Test(
        description = "WEB-02. Поиск существующей статьи",
        dataProvider = "existingArticles"
    )
    public void shouldFindExistingArticle(
        String query,
        String expectedPath,
        String expectedHeader
    ) {
        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.enterSearchQuery(query);

        assertThat(homePage.getSearchQuery())
            .as("Поле поиска должно содержать введенный запрос")
            .isEqualTo(query);

        homePage.clickSearchButton();

        ArticlePage articlePage = new ArticlePage(driver);

        assertThat(articlePage.getHeader())
            .as("Заголовок статьи должен соответствовать запросу")
            .isEqualTo(expectedHeader);

        String url = driver.getCurrentUrl();

        assertThat(url)
            .as("Браузер должен вернуть URL статьи")
            .isNotNull();

        URI uri = URI.create(url);

        assertThat(uri.getHost())
            .as("Статья должна принадлежать домену русской Википедии")
            .isEqualTo(Config.getDomain());

        assertThat(uri.getPath())
            .as("Путь должен соответствовать найденной статье")
            .isEqualTo(expectedPath);

        assertThat(articlePage.getIntroduction())
            .as("Вводный абзац должен содержать описание планеты")
            .contains("планета");
    }

    @Test(description = "WEB-03. Поиск несуществующей статьи")
    public void shouldShowMessageForNonExistingArticle() {

        String query = "QwertyZxcvb987654321";

        HomePage homePage = new HomePage(driver);
        homePage.open();
        homePage.enterSearchQuery(query);

        assertThat(homePage.getSearchQuery())
            .as("Поле поиска должно содержать введенный запрос")
            .isEqualTo(query);

        homePage.clickSearchButton();

        SearchResultsPage resultsPage = new SearchResultsPage(driver);

        assertThat(resultsPage.getHeader())
            .as("Страница должна отображать заголовок результатов поиска")
            .isEqualTo("Результаты поиска");

        assertThat(resultsPage.getNoResultsMessage())
            .as("Википедия должна сообщить об отсутствии результатов поиска")
            .isEqualTo("Соответствий запросу не найдено.");

        assertThat(resultsPage.getRepeatedSearchQuery())
            .as("Поле повторного поиска должно содержать исходный запрос")
            .isEqualTo(query);
    }
}
