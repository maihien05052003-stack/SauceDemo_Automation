
package action;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import ui.CheckoutCompleteUI;
import utils.WaitUtils;

public class CheckoutCompleteAction {

    private WebDriver driver;
    private WaitUtils waitUtils;

    public CheckoutCompleteAction(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // ===== LẤY THÔNG TIN MÀN HÌNH =====

    // Lấy tiêu đề màn hình
    public String getPageTitle() {
        WebElement element = driver.findElement(
                CheckoutCompleteUI.pageTitle
        );
        return waitUtils.waitForElementVisible(element).getText();
    }

    // Lấy tiêu đề thông báo đặt hàng thành công
    public String getCompleteHeader() {
        WebElement element = driver.findElement(
                CheckoutCompleteUI.completeHeader
        );
        return waitUtils.waitForElementVisible(element).getText();
    }

    // Lấy nội dung thông báo
    public String getCompleteText() {
        WebElement element = driver.findElement(
                CheckoutCompleteUI.completeText
        );
        return waitUtils.waitForElementVisible(element).getText();
    }

    // Kiểm tra hình ảnh giao hàng hiển thị
    public boolean isPonyExpressImageDisplayed() {
        WebElement element = driver.findElement(
                CheckoutCompleteUI.ponyExpressImage
        );
        return waitUtils.waitForElementVisible(element).isDisplayed();
    }

    // ===== BUTTON =====

    // Click Back Home
    public void clickBackHome() {
        WebElement element = driver.findElement(
                CheckoutCompleteUI.btnBackHome
        );
        waitUtils.waitForElementClickable(element).click();
    }
}
