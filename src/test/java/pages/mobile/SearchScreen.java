package pages.mobile;

import config.Config;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Quotes;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchScreen {

    private static final By SEARCH_CARD =
        By.id("org.wikipedia:id/search_card");

    private static final By SEARCH_INPUT =
        By.id("org.wikipedia:id/search_src_text");

    private static final By ARTICLE_TITLE =
        By.xpath("(.//android.widget.TextView)[1]");

    private static final By ARTICLE_DESCRIPTION =
        By.xpath("(.//android.widget.TextView)[2]");

    private final WebDriverWait wait;

    public SearchScreen(AndroidDriver driver) {
        this.wait = new WebDriverWait(driver, Config.getTimeout());
    }

    public void enterSearchQuery(String query) {
        wait.until(
            ExpectedConditions.elementToBeClickable(SEARCH_CARD)
        ).click();

        WebElement input = wait.until(
            ExpectedConditions.elementToBeClickable(SEARCH_INPUT)
        );

        input.clear();
        input.sendKeys(query);
    }

    public String getSearchQuery() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT)
        ).getText();
    }

    public String getArticleTitle(String title) {
        return getCardText(title, ARTICLE_TITLE);
    }

    public String getArticleDescription(String title) {
        return getCardText(title, ARTICLE_DESCRIPTION);
    }

    private String getCardText(String title, By field) {
        By card = articleCard(title);
        return wait.until(ExpectedConditions.refreshed(driver -> {
            WebElement element = driver.findElement(card).findElement(field);
            return element.isDisplayed() ? element.getText() : null;
        }));
    }

    private By articleCard(String title) {
        return By.xpath(
            "//*[@resource-id='org.wikipedia:id/fragment_search_results']"
                + "//android.view.View[@clickable='true']"
                + "[android.widget.TextView[1][@text=" + Quotes.escape(title) + "]]"
        );
    }

    public void openArticle(String title) {
        wait.until(
            ExpectedConditions.elementToBeClickable(articleCard(title))
        ).click();
    }
}
