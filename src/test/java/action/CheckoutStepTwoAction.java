
package action;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import ui.CheckoutStepTwoUI;
import utils.WaitUtils;

import java.util.ArrayList;
import java.util.List;

public class CheckoutStepTwoAction {

    private WebDriver driver;
    private WaitUtils waitUtils;

    public CheckoutStepTwoAction(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // ===== THÔNG TIN MÀN HÌNH =====

    // Lấy tiêu đề màn hình
    public String getPageTitle() {
        return waitUtils.waitForElementVisible(
                driver.findElement(CheckoutStepTwoUI.pageTitle)
        ).getText();
    }

    // ===== DANH SÁCH SẢN PHẨM =====

    // Lấy số lượng sản phẩm
    public int getProductCount() {
        return driver.findElements(
                CheckoutStepTwoUI.cartItems
        ).size();
    }

    // Lấy danh sách tên sản phẩm
    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();

        List<WebElement> elements = driver.findElements(
                CheckoutStepTwoUI.productNames
        );

        for (WebElement element : elements) {
            names.add(element.getText());
        }

        return names;
    }

    // Lấy danh sách mô tả sản phẩm
    public List<String> getProductDescriptions() {
        List<String> descriptions = new ArrayList<>();

        List<WebElement> elements = driver.findElements(
                CheckoutStepTwoUI.productDescriptions
        );

        for (WebElement element : elements) {
            descriptions.add(element.getText());
        }

        return descriptions;
    }

    // Lấy danh sách giá sản phẩm
    public List<Double> getProductPrices() {
        List<Double> prices = new ArrayList<>();

        List<WebElement> elements = driver.findElements(
                CheckoutStepTwoUI.productPrices
        );

        for (WebElement element : elements) {
            String price = element.getText()
                    .replace("$", "")
                    .trim();

            prices.add(Double.parseDouble(price));
        }

        return prices;
    }

    // Lấy danh sách số lượng sản phẩm
    public List<Integer> getProductQuantities() {
        List<Integer> quantities = new ArrayList<>();

        List<WebElement> elements = driver.findElements(
                CheckoutStepTwoUI.productQuantities
        );

        for (WebElement element : elements) {
            quantities.add(Integer.parseInt(element.getText()));
        }

        return quantities;
    }

    // ===== THÔNG TIN THANH TOÁN =====

    // Lấy Item Total
    public double getItemTotal() {
        String text = waitUtils.waitForElementVisible(
                driver.findElement(CheckoutStepTwoUI.itemTotal)
        ).getText();

        return Double.parseDouble(
                text.replace("Item total: $", "").trim()
        );
    }

    // Lấy Tax
    public double getTax() {
        String text = waitUtils.waitForElementVisible(
                driver.findElement(CheckoutStepTwoUI.tax)
        ).getText();

        return Double.parseDouble(
                text.replace("Tax: $", "").trim()
        );
    }

    // Lấy Total
    public double getTotal() {
        String text = waitUtils.waitForElementVisible(
                driver.findElement(CheckoutStepTwoUI.total)
        ).getText();

        return Double.parseDouble(
                text.replace("Total: $", "").trim()
        );
    }

    // ===== BUTTON =====

    // Click Finish
    public void clickFinish() {
        waitUtils.waitForElementClickable(
                driver.findElement(CheckoutStepTwoUI.btnFinish)
        ).click();
    }

    // Click Cancel
    public void clickCancel() {
        waitUtils.waitForElementClickable(
                driver.findElement(CheckoutStepTwoUI.btnCancel)
        ).click();
    }
}
