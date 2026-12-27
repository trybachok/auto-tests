package pages.mobile;

import config.Config;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomeScreen {

    private static final By NAVIGATION_BAR =
        By.id("org.wikipedia:id/main_nav_bar");

    private static final By COMMUNITY_TAB =
        By.xpath("//*[@text='Сообщество']");

    private static final By FOR_YOU_TAB =
        By.xpath("//*[@text='Для вас']");

    private static final By HOME_TAB =
        By.xpath("//*[@resource-id='org.wikipedia:id/main_nav_bar']"
            + "//*[@text='Главная']/ancestor::*[@selected='true'][1]");

    private static final By SEARCH_TAB =
        By.xpath("//*[@resource-id='org.wikipedia:id/main_nav_bar']"
            + "//*[@text='Поиск']/ancestor::*[@clickable='true'][1]");

    private final WebDriverWait wait;

    public HomeScreen(AndroidDriver driver) {
        this.wait = new WebDriverWait(driver, Config.getTimeout());
    }

    public boolean isCommunityTabVisible() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(COMMUNITY_TAB)
        ).isDisplayed();
    }

    public boolean isForYouTabVisible() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(FOR_YOU_TAB)
        ).isDisplayed();
    }

    public boolean isNavigationBarVisible() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(NAVIGATION_BAR)
        ).isDisplayed();
    }

    public boolean isHomeTabSelected() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(HOME_TAB)
        ).isSelected();
    }

    public boolean isSearchTabAvailable() {
        WebElement searchTab = wait.until(
            ExpectedConditions.elementToBeClickable(SEARCH_TAB)
        );

        return searchTab.isEnabled();
    }

    public void openSearch() {
        wait.until(
            ExpectedConditions.elementToBeClickable(SEARCH_TAB)
        ).click();
    }
}
