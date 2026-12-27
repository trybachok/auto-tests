package tests.mobile;

import org.testng.annotations.Test;
import pages.mobile.HomeScreen;
import pages.mobile.SearchScreen;

import static org.assertj.core.api.Assertions.assertThat;

public class SearchTest extends BaseMobileTest {

    @Test(description = "MOB-02. Поиск статьи о планете")
    public void shouldFindExistingArticle() {
        String query = "Марс";

        HomeScreen homeScreen = new HomeScreen(driver);
        homeScreen.openSearch();

        SearchScreen searchScreen = new SearchScreen(driver);
        searchScreen.enterSearchQuery(query);

        assertThat(searchScreen.getArticleTitle(query))
            .as("Заголовок найденной статьи должен совпадать с запросом")
            .isEqualTo(query);

        assertThat(searchScreen.getSearchQuery())
            .as("Поле поиска должно сохранять введенный запрос")
            .isEqualTo(query);

        assertThat(searchScreen.getArticleDescription(query))
            .as("Описание найденной статьи должно содержать слово «планета»")
            .contains("планета");
    }
}
