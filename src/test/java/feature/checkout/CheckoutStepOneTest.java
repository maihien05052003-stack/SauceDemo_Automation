
package feature.checkout;

import action.LoginAction;
import action.InventoryAction;
import action.CartAction;
import action.CheckoutStepOneAction;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import ui.CartUI;
import utils.Hook;

import java.time.Duration;

public class CheckoutStepOneTest extends Hook {

    private LoginAction loginAction;
    private InventoryAction inventoryAction;
    private CartAction cartAction;
    private CheckoutStepOneAction checkoutStepOneAction;

    private final String product1 = "Sauce Labs Backpack";
    private final String product2 = "Sauce Labs Bike Light";

    // Chuẩn bị dữ liệu trước mỗi test
    @BeforeMethod
    public void prepareCheckout() {

        loginAction = new LoginAction(driver);
        loginAction.login("standard_user", "secret_sauce");

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        wait.until(ExpectedConditions.urlContains("inventory.html"));

        inventoryAction = new InventoryAction(driver);

        inventoryAction.addProductToCart(product1);
        inventoryAction.addProductToCart(product2);
        inventoryAction.clickShoppingCart();

        wait.until(ExpectedConditions.urlContains("cart.html"));

// Đợi giỏ hàng hiển thị đủ 2 sản phẩm
        wait.until(ExpectedConditions.numberOfElementsToBe(
                CartUI.cartItems, 2
        ));

// Đợi nút Checkout xuất hiện
        wait.until(ExpectedConditions.elementToBeClickable(
                CartUI.btnCheckout
        ));

        cartAction = new CartAction(driver);
        cartAction.clickCheckout();

// Đợi chuyển sang Checkout Step One
        wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));

        checkoutStepOneAction = new CheckoutStepOneAction(driver);

        wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));

        checkoutStepOneAction = new CheckoutStepOneAction(driver);
    }

    // TC01: Kiểm tra tiêu đề màn hình
    @Test
    public void TC01_verifyCheckoutStepOneTitle() {
        Assert.assertEquals(
                checkoutStepOneAction.getPageTitle(),
                "Checkout: Your Information"
        );
    }

    // TC02: Kiểm tra hiển thị các trường thông tin
    @Test
    public void TC02_verifyCustomerInformationFieldsDisplayed() {
        Assert.assertTrue(driver.findElement(By.id("first-name")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("last-name")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.id("postal-code")).isDisplayed());
    }

    // TC03: Nhập thông tin hợp lệ
    @Test
    public void TC03_submitValidCustomerInformation() {
        checkoutStepOneAction.enterCustomerInformation(
                "Mai", "Hien", "100000"
        );

        checkoutStepOneAction.clickContinue();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-two.html")
        );
    }

    // TC04: Bỏ trống First Name
    @Test
    public void TC04_submitWithoutFirstName() {
        checkoutStepOneAction.enterCustomerInformation(
                "", "Hien", "100000"
        );

        checkoutStepOneAction.clickContinue();

        Assert.assertEquals(
                checkoutStepOneAction.getErrorMessage(),
                "Error: First Name is required"
        );
    }

    // TC05: Bỏ trống Last Name
    @Test
    public void TC05_submitWithoutLastName() {
        checkoutStepOneAction.enterCustomerInformation(
                "Mai", "", "100000"
        );

        checkoutStepOneAction.clickContinue();

        Assert.assertEquals(
                checkoutStepOneAction.getErrorMessage(),
                "Error: Last Name is required"
        );
    }

    // TC06: Bỏ trống Zip / Postal Code
    @Test
    public void TC06_submitWithoutPostalCode() {
        checkoutStepOneAction.enterCustomerInformation(
                "Mai", "Hien", ""
        );

        checkoutStepOneAction.clickContinue();

        Assert.assertEquals(
                checkoutStepOneAction.getErrorMessage(),
                "Error: Postal Code is required"
        );
    }

    // TC07: Bỏ trống toàn bộ thông tin
    @Test
    public void TC07_submitWithAllFieldsEmpty() {
        checkoutStepOneAction.clickContinue();

        Assert.assertEquals(
                checkoutStepOneAction.getErrorMessage(),
                "Error: First Name is required"
        );
    }

    // TC08: Nhấn Cancel quay lại Cart
    @Test
    public void TC08_clickCancelReturnToCart() {
        checkoutStepOneAction.clickCancel();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("cart.html")
        );
    }
}
