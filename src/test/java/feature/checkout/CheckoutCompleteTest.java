
package feature.checkout;

import action.LoginAction;
import action.InventoryAction;
import action.CartAction;
import action.CheckoutStepOneAction;
import action.CheckoutStepTwoAction;
import action.CheckoutCompleteAction;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import ui.CartUI;
import ui.CheckoutStepTwoUI;
import ui.CheckoutCompleteUI;
import ui.InventoryUI;
import utils.Hook;

import java.time.Duration;

public class CheckoutCompleteTest extends Hook {

    private LoginAction loginAction;
    private InventoryAction inventoryAction;
    private CartAction cartAction;
    private CheckoutStepOneAction checkoutStepOneAction;
    private CheckoutStepTwoAction checkoutStepTwoAction;
    private CheckoutCompleteAction checkoutCompleteAction;

    private WebDriverWait wait;

    private final String product1 = "Sauce Labs Backpack";
    private final String product2 = "Sauce Labs Bike Light";

    // ==================== TEST SETUP ====================

    @BeforeMethod
    public void prepareCheckoutComplete() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Login
        loginAction = new LoginAction(driver);
        loginAction.login("standard_user", "secret_sauce");
//        try {
//            WebDriverWait alertWait = new WebDriverWait(
//                    driver, Duration.ofSeconds(3)
//            );
//
//            alertWait.until(ExpectedConditions.alertIsPresent());
//
//            System.out.println("Alert content: "
//                    + driver.switchTo().alert().getText());
//
//            driver.switchTo().alert().accept();
//
//            System.out.println("Da bam OK tren Alert");
//
//        } catch (org.openqa.selenium.TimeoutException e) {
//            System.out.println("Khong phai JavaScript Alert");
//        }

// Kiểm tra alert nếu xuất hiện
        try {
            WebDriverWait alertWait = new WebDriverWait(
                    driver, Duration.ofSeconds(3)
            );

            alertWait.until(ExpectedConditions.alertIsPresent());

            System.out.println("Alert detected: " +
                    driver.switchTo().alert().getText());

            driver.switchTo().alert().accept();

        } catch (org.openqa.selenium.TimeoutException e) {
            System.out.println("No alert appeared after login");
        }

// Đợi vào Inventory
        wait.until(ExpectedConditions.urlContains("inventory.html"));

        // Add products to cart
        inventoryAction = new InventoryAction(driver);

        System.out.println("========== ADD TO CART DEBUG ==========");

// Sản phẩm 1
        System.out.println("Before add product 1: "
                + inventoryAction.getProductButtonText(product1));

        inventoryAction.addProductToCart(product1);

        System.out.println("After add product 1: "
                + inventoryAction.getProductButtonText(product1));
        System.out.println("Cart badge after product 1: "
                + inventoryAction.getCartBadgeCount());

// Sản phẩm 2
        System.out.println("Before add product 2: "
                + inventoryAction.getProductButtonText(product2));

        inventoryAction.addProductToCart(product2);

        System.out.println("After add product 2: "
                + inventoryAction.getProductButtonText(product2));
        System.out.println("Cart badge after product 2: "
                + inventoryAction.getCartBadgeCount());

        // Open cart
        // Open cart
        System.out.println("========== CART DEBUG ==========");
        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Product count: " +
                driver.findElements(ui.InventoryUI.inventoryItems).size());
        System.out.println("Cart badge: " +
                driver.findElements(ui.InventoryUI.cartBadge).size());

        if (driver.findElements(ui.InventoryUI.cartBadge).size() > 0) {
            System.out.println("Cart badge value: " +
                    driver.findElement(ui.InventoryUI.cartBadge).getText());
        }

        System.out.println("Shopping cart displayed: " +
                driver.findElement(ui.InventoryUI.shoppingCart).isDisplayed());

        inventoryAction.clickShoppingCart();

        System.out.println("URL after clicking cart: " + driver.getCurrentUrl());

        wait.until(ExpectedConditions.urlContains("cart.html"));

        // Click Checkout
        cartAction = new CartAction(driver);

        wait.until(
                ExpectedConditions.elementToBeClickable(CartUI.btnCheckout)
        );

        cartAction.clickCheckout();

        wait.until(ExpectedConditions.urlContains("checkout-step-one.html"));

        // Enter customer information
        checkoutStepOneAction = new CheckoutStepOneAction(driver);
        checkoutStepOneAction.enterCustomerInformation(
                "Mai",
                "Hien",
                "100000"
        );

        checkoutStepOneAction.clickContinue();

        wait.until(ExpectedConditions.or(
                ExpectedConditions.urlContains("checkout-step-two.html"),
                ExpectedConditions.visibilityOfElementLocated(
                        ui.CheckoutStepOneUI.lblErrorMessage
                )
        ));

        if (driver.getCurrentUrl().contains("checkout-step-one.html")) {
            System.out.println(
                    "Checkout Error: "
                            + checkoutStepOneAction.getErrorMessage()
            );
        }

        // Open Checkout Overview
        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));

        checkoutStepTwoAction = new CheckoutStepTwoAction(driver);

        wait.until(
                ExpectedConditions.numberOfElementsToBe(
                        CheckoutStepTwoUI.cartItems, 2
                )
        );

        // Finish checkout
        checkoutStepTwoAction.clickFinish();

        wait.until(ExpectedConditions.urlContains("checkout-complete.html"));

        checkoutCompleteAction = new CheckoutCompleteAction(driver);
    }

    // ==================== TC01 - TC04: PAGE INFORMATION ====================

    // TC01: Verify Checkout Complete URL
    @Test
    public void TC01_verifyCheckoutCompleteURL() {
        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-complete.html")
        );
    }

    // TC02: Verify page title
    @Test
    public void TC02_verifyCheckoutCompleteTitle() {
        Assert.assertEquals(
                checkoutCompleteAction.getPageTitle(),
                "Checkout: Complete!"
        );
    }

    // TC03: Verify complete header
    @Test
    public void TC03_verifyCompleteHeader() {
        Assert.assertEquals(
                checkoutCompleteAction.getCompleteHeader(),
                "Thank you for your order!"
        );
    }

    // TC04: Verify complete message
    @Test
    public void TC04_verifyCompleteText() {
        Assert.assertEquals(
                checkoutCompleteAction.getCompleteText(),
                "Your order has been dispatched, and will arrive just as fast as the pony can get there!"
        );
    }

    // ==================== TC05 - TC07: ORDER CONFIRMATION ====================

    // TC05: Verify confirmation message is displayed
    @Test
    public void TC05_verifyCompleteMessageDisplayed() {
        Assert.assertTrue(
                driver.findElement(CheckoutCompleteUI.completeHeader).isDisplayed()
        );
    }

    // TC06: Verify delivery image is displayed
    @Test
    public void TC06_verifyPonyExpressImageDisplayed() {
        Assert.assertTrue(
                checkoutCompleteAction.isPonyExpressImageDisplayed()
        );
    }

    // TC07: Verify Back Home button is displayed
    @Test
    public void TC07_verifyBackHomeButtonDisplayed() {
        Assert.assertTrue(
                driver.findElement(CheckoutCompleteUI.btnBackHome).isDisplayed()
        );
    }

    // ==================== TC08 - TC12: BUTTON & NAVIGATION ====================

    // TC08: Verify Back Home button is enabled
    @Test
    public void TC08_verifyBackHomeButtonEnabled() {
        Assert.assertTrue(
                driver.findElement(CheckoutCompleteUI.btnBackHome).isEnabled()
        );
    }

    // TC09: Verify Back Home button text
    @Test
    public void TC09_verifyBackHomeButtonText() {
        Assert.assertEquals(
                driver.findElement(CheckoutCompleteUI.btnBackHome).getText(),
                "Back Home"
        );
    }

    // TC10: Click Back Home returns to Inventory
    @Test
    public void TC10_clickBackHomeReturnToInventory() {
        checkoutCompleteAction.clickBackHome();

        wait.until(ExpectedConditions.urlContains("inventory.html"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html")
        );
    }

    // TC11: Verify inventory page after clicking Back Home
    @Test
    public void TC11_verifyInventoryPageAfterBackHome() {
        checkoutCompleteAction.clickBackHome();

        wait.until(ExpectedConditions.urlContains("inventory.html"));

        Assert.assertEquals(
                inventoryAction.getPageTitle(),
                "Products"
        );
    }

    // TC12: Verify cart is empty after successful checkout
    @Test
    public void TC12_verifyCartEmptyAfterCheckout() {
        Assert.assertFalse(
                driver.findElements(InventoryUI.cartBadge).size() > 0,
                "Giỏ hàng phải trống sau khi hoàn tất đơn hàng"
        );
    }
}
