package pages.web;

import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;

public class ArticlePage {

    private static final By HEADING =
        By.id("firstHeading");

    private static final By INTRODUCTION =
        By.cssSelector("#mw-content-text section[data-mw-section-id='0'] > p");

    private static final By ARTICLE_NOT_FOUND_MESSAGE =
        By.cssSelector(".mw-search-nonefound");

    private static final By REPEATED_SEARCH_INPUT =
        By.cssSelector("#searchText input[name='search']");

    private static final By SUN_LINK =
        By.cssSelector("a#mwyw[rel='mw:WikiLink'][title='Солнце']");

    private final WebDriverWait wait;

    private final WebDriver driver;

    public ArticlePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Config.getTimeout());
    }

    public void open(String path) {
        URI uri = URI.create(Config.getBaseUrl());
        driver.get(uri.resolve(path).toString());
    }

    public String getHeader() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                HEADING
            )
        ).getText();
    }

    public String getIntroduction() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                INTRODUCTION
            )
        ).getText();
    }

    public String getArticleNotFoundMessage() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                ARTICLE_NOT_FOUND_MESSAGE
            )
        ).getText();
    }

    public String getRepeatedSearchQuery() {
        WebElement searchInput = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                REPEATED_SEARCH_INPUT
            )
        );
        return searchInput.getAttribute("value");
    }

    public void clickSunLink() {
        wait.until(
            ExpectedConditions.elementToBeClickable(SUN_LINK)
        ).click();
    }
}
