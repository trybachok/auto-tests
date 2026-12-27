package tests.mobile;

import org.testng.annotations.Test;
import pages.mobile.ArticleScreen;
import pages.mobile.HomeScreen;
import pages.mobile.SearchScreen;

import static org.assertj.core.api.Assertions.assertThat;

public class ArticleTest extends BaseMobileTest {

    @Test(description = "MOB-03. Открытие статьи из результатов поиска")
    public void shouldOpenArticleFromSearchResults() {
        String query = "Марс";

        HomeScreen homeScreen = new HomeScreen(driver);
        homeScreen.openSearch();

        SearchScreen searchScreen = new SearchScreen(driver);
        searchScreen.enterSearchQuery(query);
        searchScreen.openArticle(query);

        ArticleScreen articleScreen = new ArticleScreen(driver);

        assertThat(articleScreen.getTitle())
            .as("Заголовок открытой статьи должен совпадать с запросом")
            .isEqualTo(query);

        assertThat(articleScreen.getIntroduction())
            .as("Вводный абзац должен содержать описание планеты")
            .containsIgnoringWhitespaces("планета Солнечной системы");
    }
}
