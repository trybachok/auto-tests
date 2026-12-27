package pages.mobile;

import config.Config;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Quotes;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.stream.Collectors;

public class ArticleScreen {

    private static final By TITLE =
        By.xpath("//*[@resource-id='pcs-edit-section-title-description']"
            + "/preceding-sibling::android.widget.TextView[1]");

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
        String title = Quotes.escape(getTitle());
        By introductionText = By.xpath(
            "(//*[@resource-id='pcs']//android.view.View"
                + "[android.widget.TextView[1][@text=" + title + "]]"
                + "[not(*[@resource-id='pcs-edit-section-title-description'])])[1]"
                + "//android.widget.TextView"
        );

        List<WebElement> elements = wait.until(
            ExpectedConditions.presenceOfAllElementsLocatedBy(
                introductionText
            )
        );

        return elements.stream()
            .map(WebElement::getText)
            .collect(Collectors.joining(" "));
    }
}
