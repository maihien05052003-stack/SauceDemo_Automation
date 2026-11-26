package feature.cart;

import action.CartAction;
import action.InventoryAction;
import action.LoginAction;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ui.InventoryUI;
import utils.Hook;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import java.util.List;

public class CartTest extends Hook {

    private LoginAction loginAction;
    private InventoryAction inventoryAction;
    private CartAction cartAction;

    // Dữ liệu kiểm thử
    private final String product1 = "Sauce Labs Backpack";
    private final String product2 = "Sauce Labs Bike Light";

    // Đăng nhập và thêm sản phẩm vào giỏ trước mỗi test
    @BeforeMethod
    public void prepareCart() {

        loginAction = new LoginAction(driver);

        // Đăng nhập
        loginAction.login("standard_user", "secret_sauce");

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        // Chờ chuyển đến Inventory
        wait.until(ExpectedConditions.urlContains("inventory.html"));

        // Chờ tiêu đề Products xuất hiện
        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                InventoryUI.pageTitle,
                "Products"
        ));

        // Chờ danh sách có đủ 6 sản phẩm
        wait.until(ExpectedConditions.numberOfElementsToBe(
                InventoryUI.inventoryItems,
                6
        ));

        // Chờ đúng sản phẩm đầu tiên xuất hiện
        wait.until(ExpectedConditions.presenceOfElementLocated(
                org.openqa.selenium.By.xpath(
                        "//*[contains(@class,'inventory_item_name') and normalize-space()='Sauce Labs Backpack']"
                )
        ));

        inventoryAction = new InventoryAction(driver);

        // Thêm 2 sản phẩm vào giỏ
        inventoryAction.addProductToCart(product1);
        inventoryAction.addProductToCart(product2);

        // Mở giỏ hàng (chỉ click một lần)
        inventoryAction.clickShoppingCart();

        // Chờ chuyển đến Cart
        wait.until(ExpectedConditions.urlContains("cart.html"));

        // Chờ giỏ hàng có đủ 2 sản phẩm
        wait.until(ExpectedConditions.numberOfElementsToBe(
                ui.CartUI.cartItems,
                2
        ));

        cartAction = new CartAction(driver);
    }

    // TC01: Kiểm tra tiêu đề màn hình
    @Test
    public void tc01_verifyCartPageTitle() {

        Assert.assertEquals(
                cartAction.getPageTitle(),
                "Your Cart"
        );
    }

    // TC02: Kiểm tra số lượng sản phẩm trong giỏ
    @Test
    public void tc02_verifyCartItemCount() {

        Assert.assertEquals(
                cartAction.getCartItemCount(),
                2
        );
    }

    // TC03: Kiểm tra tên sản phẩm hiển thị
    @Test
    public void tc03_verifyProductNamesDisplayed() {

        List<String> names = cartAction.getProductNames();

        Assert.assertTrue(names.contains(product1));
        Assert.assertTrue(names.contains(product2));
    }

    // TC04: Kiểm tra giá sản phẩm hiển thị
    @Test
    public void tc04_verifyProductPricesDisplayed() {

        List<Double> prices = cartAction.getProductPrices();

        Assert.assertEquals(prices.size(), 2);

        for (Double price : prices) {
            Assert.assertTrue(
                    price > 0,
                    "Giá sản phẩm phải lớn hơn 0"
            );
        }
    }

    // TC05: Kiểm tra số lượng từng sản phẩm
    @Test
    public void tc05_verifyProductQuantities() {

        List<Integer> quantities =
                cartAction.getProductQuantities();

        Assert.assertEquals(quantities.size(), 2);

        for (Integer quantity : quantities) {
            Assert.assertEquals(
                    quantity.intValue(),
                    1
            );
        }
    }

    // TC06: Kiểm tra mô tả sản phẩm hiển thị
    @Test
    public void tc06_verifyProductDescriptionsDisplayed() {

        Assert.assertEquals(
                driver.findElements(
                        ui.CartUI.productDescriptions
                ).size(),
                2
        );
    }

    // TC07: Kiểm tra sản phẩm đầu tiên tồn tại trong giỏ
    @Test
    public void tc07_verifyFirstProductExists() {

        Assert.assertTrue(
                cartAction.isProductDisplayed(product1)
        );
    }

    // TC08: Kiểm tra sản phẩm thứ hai tồn tại trong giỏ
    @Test
    public void tc08_verifySecondProductExists() {

        Assert.assertTrue(
                cartAction.isProductDisplayed(product2)
        );
    }

    // TC09: Xóa một sản phẩm khỏi giỏ
    @Test
    public void tc09_removeOneProductFromCart() {

        cartAction.removeProduct(product1);

        Assert.assertEquals(
                cartAction.getCartItemCount(),
                1
        );

        Assert.assertFalse(
                cartAction.isProductDisplayed(product1)
        );
    }

    // TC10: Xóa sản phẩm còn lại khỏi giỏ
    @Test
    public void tc10_removeSecondProductFromCart() {

        cartAction.removeProduct(product2);

        Assert.assertEquals(
                cartAction.getCartItemCount(),
                1
        );

        Assert.assertFalse(
                cartAction.isProductDisplayed(product2)
        );
    }

    // TC11: Kiểm tra giỏ hàng trống sau khi xóa tất cả sản phẩm
    @Test
    public void tc11_verifyCartEmptyAfterRemovingAllProducts() {

        cartAction.removeProduct(product1);
        cartAction.removeProduct(product2);

        Assert.assertEquals(
                cartAction.getCartItemCount(),
                0
        );
    }

    // TC12: Kiểm tra nút Continue Shopping
    @Test
    public void tc12_verifyContinueShoppingButtonDisplayed() {

        Assert.assertTrue(
                driver.findElement(
                        ui.CartUI.btnContinueShopping
                ).isDisplayed()
        );
    }

    // TC13: Kiểm tra nút Checkout
    @Test
    public void tc13_verifyCheckoutButtonDisplayed() {

        Assert.assertTrue(
                driver.findElement(
                        ui.CartUI.btnCheckout
                ).isDisplayed()
        );
    }

    // TC14: Kiểm tra chức năng Continue Shopping
    @Test
    public void tc14_clickContinueShopping() {

        cartAction.clickContinueShopping();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Không quay lại màn hình Inventory"
        );
    }

    // TC15: Kiểm tra chức năng Checkout
    @Test
    public void tc15_clickCheckout() {

        cartAction.clickCheckout();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-one.html"),
                "Không chuyển đến màn hình Checkout"
        );
    }
}

