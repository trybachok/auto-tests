package pages.web;

import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;

public class ArticlePage {

    private static final By HEADING =
        By.id("firstHeading");

    private static final String INTRODUCTION_SELECTOR =
        "#mw-content-text section[data-mw-section-id='0'] > p:first-of-type";

    private static final By INTRODUCTION =
        By.cssSelector(INTRODUCTION_SELECTOR);

    private static final By SUN_LINK =
        By.cssSelector(INTRODUCTION_SELECTOR + " a[title='Солнце']");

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

    public void clickSunLink() {
        wait.until(
            ExpectedConditions.elementToBeClickable(SUN_LINK)
        ).click();
    }
}
