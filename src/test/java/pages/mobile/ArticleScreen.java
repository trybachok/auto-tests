package pages.mobile;

import config.Config;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.stream.Collectors;

public class ArticleScreen {

    private static final By TITLE =
        By.xpath("//*[@resource-id='pcs']"
            + "/android.view.View[1]/android.widget.TextView[1]");

    private static final By INTRODUCTION_TEXT =
        By.xpath("//*[@resource-id='pcs']"
            + "/android.view.View[2]"
            + "/android.view.View[3]"
            + "//android.widget.TextView");

    private final WebDriverWait wait;

    public ArticleScreen(AndroidDriver driver) {
        this.wait = new WebDriverWait(driver, Config.getTimeout());
    }

    public String getTitle() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(TITLE)
        ).getText();
    }

    public String getIntroduction() {
        List<WebElement> elements = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(
                INTRODUCTION_TEXT
            )
        );

        return elements.stream()
            .map(WebElement::getText)
            .collect(Collectors.joining(" "));
    }
}
