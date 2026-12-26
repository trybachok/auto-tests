package pages.web;

import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ArticlePage {

    private static final By HEADING =
        By.id("firstHeading");

    private static final By INTRODUCTION =
        By.cssSelector("#mw-content-text section[data-mw-section-id='0'] > p");

    private final WebDriverWait wait;

    public ArticlePage(WebDriver driver) {
        this.wait = new WebDriverWait(driver, Config.getTimeout());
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
}
