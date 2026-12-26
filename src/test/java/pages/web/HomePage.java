package pages.web;

import config.Config;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

    private static final By HEADING =
        By.cssSelector("h1.main-top-header");

    private static final By SEARCH_INPUT =
        By.cssSelector("#searchform input[name='search']");

    private static final By SEARCH_BUTTON =
        By.cssSelector("#searchform button");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Config.getTimeout());
    }

    public void open() {
        driver.get(Config.getBaseUrl());
    }

    public String getHeading() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(HEADING)
        ).getText();
    }

    public void enterSearchQuery(String query) {
        WebElement input = wait.until(
            ExpectedConditions.elementToBeClickable(SEARCH_INPUT)
        );

        input.clear();
        input.sendKeys(query);
    }

    public String getSearchQuery() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT)
        ).getDomProperty("value");
    }

    public boolean isSearchButtonAvailable() {
        WebElement button = wait.until(
            ExpectedConditions.visibilityOfElementLocated(SEARCH_BUTTON)
        );

        return button.isEnabled();
    }

    public void clickSearchButton() {
        wait.until(
            ExpectedConditions.refreshed(
                webDriver -> {

                    WebElement button = webDriver.findElement(SEARCH_BUTTON);

                    if (!button.isDisplayed() || !button.isEnabled()) {
                        return false;
                    }

                    button.click();
                    return true;
                }
            )
        );
    }
}
