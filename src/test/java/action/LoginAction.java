
package action;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import ui.LoginUI;
import utils.WaitUtils;

public class LoginAction {

    private WebDriver driver;
    private WaitUtils waitUtils;

    public LoginAction(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    public void enterUsername(String username) {
        WebElement usernameField = waitUtils.waitForElementVisible(
                driver.findElement(LoginUI.txtUsername)
        );

        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement passwordField = waitUtils.waitForElementVisible(
                driver.findElement(LoginUI.txtPassword)
        );

        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLogin() {
        waitUtils.waitForElementClickable(
                driver.findElement(LoginUI.btnLogin)
        ).click();
    }
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        return waitUtils.waitForElementVisible(
                driver.findElement(LoginUI.lblErrorMessage)
        ).getText();
    }

    public boolean isErrorMessageDisplayed() {
        return waitUtils.waitForElementVisible(
                driver.findElement(LoginUI.lblErrorMessage)
        ).isDisplayed();
    }
}
