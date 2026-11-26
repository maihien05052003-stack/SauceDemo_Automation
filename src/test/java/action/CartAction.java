
package action;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import ui.CartUI;
import utils.WaitUtils;

import java.util.ArrayList;
import java.util.List;

public class CartAction {

    private WebDriver driver;
    private WaitUtils waitUtils;

    public CartAction(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // ===== THÔNG TIN MÀN HÌNH =====

    // Lấy tiêu đề màn hình
    public String getPageTitle() {
        return waitUtils.waitForElementVisible(
                driver.findElement(CartUI.pageTitle)
        ).getText();
    }

    // ===== DANH SÁCH SẢN PHẨM =====

    // Lấy số lượng sản phẩm trong giỏ
    public int getCartItemCount() {
        return driver.findElements(CartUI.cartItems).size();
    }

    // Lấy danh sách tên sản phẩm
    public List<String> getProductNames() {
        List<String> productNames = new ArrayList<>();

        List<WebElement> elements =
                driver.findElements(CartUI.productNames);

        for (WebElement element : elements) {
            productNames.add(element.getText());
        }

        return productNames;
    }

    // Lấy danh sách giá sản phẩm
    public List<Double> getProductPrices() {
        List<Double> prices = new ArrayList<>();

        List<WebElement> elements =
                driver.findElements(CartUI.productPrices);

        for (WebElement element : elements) {
            String price = element.getText()
                    .replace("$", "")
                    .trim();

            prices.add(Double.parseDouble(price));
        }

        return prices;
    }

    // Lấy số lượng từng sản phẩm
    public List<Integer> getProductQuantities() {
        List<Integer> quantities = new ArrayList<>();

        List<WebElement> elements =
                driver.findElements(CartUI.productQuantities);

        for (WebElement element : elements) {
            quantities.add(
                    Integer.parseInt(element.getText())
            );
        }

        return quantities;
    }

    // Kiểm tra sản phẩm có hiển thị không
    public boolean isProductDisplayed(String productName) {
        List<String> productNames = getProductNames();

        return productNames.contains(productName);
    }

    // ===== THAO TÁC SẢN PHẨM =====

    // Xóa sản phẩm theo tên
    public void removeProduct(String productName) {
        int index = getProductNames().indexOf(productName);

        if (index == -1) {
            throw new RuntimeException(
                    "Không tìm thấy sản phẩm: " + productName
            );
        }

        List<WebElement> buttons =
                driver.findElements(CartUI.btnRemove);

        waitUtils.waitForElementClickable(
                buttons.get(index)
        ).click();
    }

    // ===== CÁC NÚT CHỨC NĂNG =====

    // Click Continue Shopping
    public void clickContinueShopping() {
        waitUtils.waitForElementClickable(
                driver.findElement(CartUI.btnContinueShopping)
        ).click();
    }

    // Click Checkout
    public void clickCheckout() {
        waitUtils.waitForElementClickable(
                driver.findElement(CartUI.btnCheckout)
        ).click();
    }
}
