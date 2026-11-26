
package action;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import ui.CheckoutStepOneUI;
import utils.WaitUtils;

public class CheckoutStepOneAction {

    private WebDriver driver;
    private WaitUtils waitUtils;

    public CheckoutStepOneAction(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // Lấy tiêu đề màn hình
    public String getPageTitle() {
        return waitUtils.waitForElementVisible(
                driver.findElement(CheckoutStepOneUI.pageTitle)
        ).getText();
    }

    // Nhập First Name
    public void enterFirstName(String firstName) {
        WebElement element = waitUtils.waitForElementVisible(
                driver.findElement(CheckoutStepOneUI.txtFirstName)
        );
        element.clear();
        element.sendKeys(firstName);
    }

    // Nhập Last Name
    public void enterLastName(String lastName) {
        WebElement element = waitUtils.waitForElementVisible(
                driver.findElement(CheckoutStepOneUI.txtLastName)
        );
        element.clear();
        element.sendKeys(lastName);
    }

    // Nhập Zip / Postal Code
    public void enterPostalCode(String postalCode) {
        WebElement element = waitUtils.waitForElementVisible(
                driver.findElement(CheckoutStepOneUI.txtPostalCode)
        );
        element.clear();
        element.sendKeys(postalCode);
    }

    // Click Continue
    public void clickContinue() {
        waitUtils.waitForElementClickable(
                driver.findElement(CheckoutStepOneUI.btnContinue)
        ).click();
    }

    // Click Cancel
    public void clickCancel() {
        waitUtils.waitForElementClickable(
                driver.findElement(CheckoutStepOneUI.btnCancel)
        ).click();
    }

    // Lấy thông báo lỗi
    public String getErrorMessage() {
        return waitUtils.waitForElementVisible(
                driver.findElement(CheckoutStepOneUI.lblErrorMessage)
        ).getText();
    }

    // Kiểm tra thông báo lỗi hiển thị
    public boolean isErrorMessageDisplayed() {
        return waitUtils.waitForElementVisible(
                driver.findElement(CheckoutStepOneUI.lblErrorMessage)
        ).isDisplayed();
    }

    // Đóng thông báo lỗi
    public void closeErrorMessage() {
        waitUtils.waitForElementClickable(
                driver.findElement(CheckoutStepOneUI.btnErrorClose)
        ).click();
    }

    // Nhập toàn bộ thông tin khách hàng
    public void enterCustomerInformation(
            String firstName,
            String lastName,
            String postalCode
    ) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }
}
