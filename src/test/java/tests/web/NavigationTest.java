package tests.web;

import config.Config;
import org.testng.annotations.Test;
import pages.web.ArticlePage;

import java.net.URI;

import static org.assertj.core.api.Assertions.assertThat;

public class NavigationTest extends BaseWebTest {

    @Test(description = "WEB-04. Переход между статьями по внутренней ссылке")
    public void shouldOpenArticleByInternalLink() {
        ArticlePage articlePage = new ArticlePage(driver);

        articlePage.open("/wiki/Марс");

        assertThat(articlePage.getHeader())
            .as("Браузер должен открыть статью о Марсе")
            .isEqualTo("Марс");

        articlePage.clickSunLink();

        assertThat(articlePage.getHeader())
            .as("Браузер должен открыть статью о Солнце")
            .isEqualTo("Солнце");

        String url = driver.getCurrentUrl();

        assertThat(url)
            .as("Браузер должен вернуть URL статьи")
            .isNotNull();

        URI uri = URI.create(url);

        assertThat(uri.getHost())
            .as("Статья должна принадлежать домену русской Википедии")
            .isEqualTo(Config.getDomain());

        assertThat(uri.getPath())
            .as("Путь должен соответствовать статье о Солнце")
            .isEqualTo("/wiki/Солнце");
    }
}
