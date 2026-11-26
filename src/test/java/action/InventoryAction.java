
package action;

import org.openqa.selenium.*;
        import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import org.openqa.selenium.support.ui.WebDriverWait;
import ui.InventoryUI;
import utils.WaitUtils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class InventoryAction {

    private WebDriver driver;
    private WaitUtils waitUtils;

    public InventoryAction(WebDriver driver) {
        this.driver = driver;
        this.waitUtils = new WaitUtils(driver);
    }

    // ===== THÔNG TIN MÀN HÌNH =====

    // Lấy tiêu đề màn hình
    public String getPageTitle() {
        return waitUtils.waitForElementVisible(
                driver.findElement(InventoryUI.pageTitle)
        ).getText();
    }

    // Kiểm tra logo hiển thị
    public boolean isLogoDisplayed() {
        return waitUtils.waitForElementVisible(
                driver.findElement(InventoryUI.appLogo)
        ).isDisplayed();
    }

    // ===== DANH SÁCH SẢN PHẨM =====

    // Lấy số lượng sản phẩm
    public int getProductCount() {
        return driver.findElements(
                InventoryUI.inventoryItems
        ).size();
    }

    // Lấy danh sách tên sản phẩm
    public List<String> getProductNames() {
        List<String> productNames = new ArrayList<>();

        List<WebElement> elements =
                driver.findElements(InventoryUI.inventoryItemNames);

        for (WebElement element : elements) {
            productNames.add(element.getText().trim());
        }

        return productNames;
    }

    // Lấy danh sách giá sản phẩm
    public List<Double> getProductPrices() {
        List<Double> prices = new ArrayList<>();

        List<WebElement> elements =
                driver.findElements(InventoryUI.inventoryItemPrices);

        for (WebElement element : elements) {
            String price = element.getText()
                    .replace("$", "")
                    .trim();

            prices.add(Double.parseDouble(price));
        }

        return prices;
    }

    // Lấy số lượng mô tả sản phẩm
    public int getProductDescriptionCount() {
        return driver.findElements(
                InventoryUI.productDescriptions
        ).size();
    }

    // Kiểm tra tất cả ảnh sản phẩm hiển thị và tải thành công
    public boolean areAllProductImagesDisplayed() {

        List<WebElement> images =
                driver.findElements(InventoryUI.inventoryItemImages);

        if (images.size() != 6) {
            return false;
        }

        for (WebElement image : images) {

            if (!image.isDisplayed()) {
                return false;
            }

            Boolean imageLoaded = (Boolean)
                    ((JavascriptExecutor) driver).executeScript(
                            "return arguments[0].complete && arguments[0].naturalWidth > 0;",
                            image
                    );

            if (imageLoaded == null || !imageLoaded) {
                return false;
            }
        }

        return true;
    }

    // ===== SẮP XẾP SẢN PHẨM =====

    // Options: az, za, lohi, hilo
    public void sortProducts(String option) {

        WebElement dropdown = waitUtils.waitForElementVisible(
                driver.findElement(InventoryUI.sortDropdown)
        );

        Select select = new Select(dropdown);
        select.selectByValue(option);
    }

    // ===== TÌM NÚT SẢN PHẨM =====

    // Tìm nút theo tên sản phẩm
    private WebElement getProductButton(String productName) {

        By buttonLocator = By.xpath(
                "//div[contains(@class,'inventory_item')]"
                        + "[.//*[contains(@class,'inventory_item_name') "
                        + "and normalize-space()='" + productName + "']]"
                        + "//button[contains(@class,'btn_inventory')]"
        );

        return waitUtils.waitForElementClickable(
                driver.findElement(buttonLocator)
        );
    }

    // Lấy text nút Add to cart / Remove
    public String getProductButtonText(String productName) {
        return getProductButton(productName).getText();
    }

    // ===== GIỎ HÀNG =====

    // Thêm sản phẩm vào giỏ
    public void addProductToCart(String productName) {
        getProductButton(productName).click();
    }

    // Xóa sản phẩm khỏi giỏ
    public void removeProductFromCart(String productName) {
        getProductButton(productName).click();
    }

    // Lấy số lượng sản phẩm trong giỏ
    public int getCartBadgeCount() {

        List<WebElement> badges =
                driver.findElements(InventoryUI.cartBadge);

        if (badges.isEmpty()) {
            return 0;
        }

        return Integer.parseInt(badges.get(0).getText());
    }

    // Kiểm tra cart badge hiển thị
    public boolean isCartBadgeDisplayed() {
        return !driver.findElements(
                InventoryUI.cartBadge
        ).isEmpty();
    }

    // Click biểu tượng giỏ hàng
    public void clickShoppingCart() {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        wait.ignoring(StaleElementReferenceException.class)
                .until(ExpectedConditions.elementToBeClickable(
                        InventoryUI.shoppingCart
                )).click();
    }
}
