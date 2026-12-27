package tests.web;

import config.Config;
import org.testng.annotations.Test;
import pages.web.HomePage;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;

public final class HomePageTest extends BaseWebTest {

    @Test(description = "WEB-01. Открытие главной страницы Википедии")
    public void shouldOpenHomePage() {

        HomePage homePage = new HomePage(driver);
        homePage.open();

        String url = driver.getCurrentUrl();

        assertThat(url)
            .as("Браузер должен вернуть URL текущей страницы")
            .isNotNull();

        URI uri = URI.create(url);

        assertThat(uri.getHost())
            .as("Главная страница должна принадлежать домену русской Википедии")
            .isEqualTo(Config.getDomain());

        assertThat(uri.getPath())
            .as("Браузер должен открыть заглавную страницу")
            .isEqualTo("/wiki/Заглавная_страница");

        assertThat(homePage.getHeading())
            .as("Заголовок страницы должен содержать приветствие")
            .containsIgnoringWhitespaces("Добро пожаловать в Википедию");

        String query = "Марс";

        homePage.enterSearchQuery(query);

        assertThat(homePage.getSearchQuery())
            .as("Поле поиска должно содержать введенный запрос")
            .isEqualTo(query);

        assertThat(homePage.isSearchButtonAvailable())
            .as("Кнопка поиска должна быть доступна")
            .isTrue();
    }
}
