package pages.web;

import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SearchResultsPage {

    private static final By HEADING =
        By.id("firstHeading");

    private static final By NO_RESULTS_MESSAGE =
        By.cssSelector(".mw-search-nonefound");

    private static final By REPEATED_SEARCH_INPUT =
        By.cssSelector("#searchText input[name='search']");

    private final WebDriverWait wait;

    public SearchResultsPage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Config.getTimeout());
    }

    public String getHeader() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(HEADING)).getText();
    }

    public String getNoResultsMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(NO_RESULTS_MESSAGE)).getText();
    }

    public String getRepeatedSearchQuery() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(REPEATED_SEARCH_INPUT))
            .getDomProperty("value");
    }
}
