package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {
    private WebDriverWait wait;

    public WaitUtils(WebDriver driver) {
        int explicitWait = Integer.parseInt(
                ConfigReader.getProperty("explicitWait")
        );

        wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(explicitWait)
        );
    }

    // Chờ phần tử hiển thị
    public WebElement waitForElementVisible(WebElement element) {
        return wait.until(
                ExpectedConditions.visibilityOf(element)
        );
    }

    // Chờ phần tử có thể click
    public WebElement waitForElementClickable(WebElement element) {
        return wait.until(
                ExpectedConditions.elementToBeClickable(element)
        );
    }
}
