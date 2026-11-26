
package feature.checkout;

import action.LoginAction;
import action.InventoryAction;
import action.CartAction;
import action.CheckoutStepOneAction;
import action.CheckoutStepTwoAction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import ui.CartUI;
import ui.CheckoutStepTwoUI;
import utils.Hook;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class CheckoutStepTwoTest extends Hook {

    private LoginAction loginAction;
    private InventoryAction inventoryAction;
    private CartAction cartAction;
    private CheckoutStepOneAction checkoutStepOneAction;
    private CheckoutStepTwoAction checkoutStepTwoAction;

    private WebDriverWait wait;

    private final String product1 = "Sauce Labs Backpack";
    private final String product2 = "Sauce Labs Bike Light";

    // ==================== TEST SETUP ====================

    @BeforeMethod
    public void prepareCheckoutOverview() {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Login
        loginAction = new LoginAction(driver);
        loginAction.login("standard_user", "secret_sauce");

        wait.until(ExpectedConditions.urlContains("inventory.html"));

        // Add products to cart
        inventoryAction = new InventoryAction(driver);
        inventoryAction.addProductToCart(product1);
        inventoryAction.addProductToCart(product2);

        // Open cart
        inventoryAction.clickShoppingCart();

        wait.until(ExpectedConditions.urlContains("cart.html"));
        wait.until(ExpectedConditions.numberOfElementsToBe(CartUI.cartItems, 2));

        // Click Checkout
        cartAction = new CartAction(driver);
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

        // Open Checkout Overview
        wait.until(ExpectedConditions.urlContains("checkout-step-two.html"));

        checkoutStepTwoAction = new CheckoutStepTwoAction(driver);

        wait.until(
                ExpectedConditions.numberOfElementsToBe(
                        CheckoutStepTwoUI.cartItems, 2
                )
        );
    }

    // ==================== TC01 - TC05: PAGE INFORMATION ====================

    // TC01: Verify Checkout Overview URL
    @Test
    public void TC01_verifyCheckoutOverviewURL() {
        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-two.html")
        );
    }

    // TC02: Verify page title
    @Test
    public void TC02_verifyCheckoutOverviewTitle() {
        Assert.assertEquals(
                checkoutStepTwoAction.getPageTitle(),
                "Checkout: Overview"
        );
    }

    // TC03: Verify product list is displayed
    @Test
    public void TC03_verifyProductListDisplayed() {
        List<WebElement> products =
                driver.findElements(CheckoutStepTwoUI.cartItems);

        Assert.assertEquals(products.size(), 2);

        for (WebElement product : products) {
            Assert.assertTrue(product.isDisplayed());
        }
    }

    // TC04: Verify product count
    @Test
    public void TC04_verifyProductCount() {
        Assert.assertEquals(
                checkoutStepTwoAction.getProductCount(),
                2
        );
    }

    // TC05: Verify product names
    @Test
    public void TC05_verifyProductNames() {
        List<String> expectedNames =
                Arrays.asList(product1, product2);

        Assert.assertEquals(
                checkoutStepTwoAction.getProductNames(),
                expectedNames
        );
    }

    // ==================== TC06 - TC09: PRODUCT INFORMATION ====================

    // TC06: Verify product descriptions
    @Test
    public void TC06_verifyProductDescriptions() {
        List<String> descriptions =
                checkoutStepTwoAction.getProductDescriptions();

        Assert.assertEquals(descriptions.size(), 2);

        for (String description : descriptions) {
            Assert.assertFalse(
                    description.trim().isEmpty(),
                    "Mô tả sản phẩm không được để trống"
            );
        }
    }

    // TC07: Verify product prices
    @Test
    public void TC07_verifyProductPrices() {
        List<Double> expectedPrices =
                Arrays.asList(29.99, 9.99);

        Assert.assertEquals(
                checkoutStepTwoAction.getProductPrices(),
                expectedPrices
        );
    }

    // TC08: Verify product quantities
    @Test
    public void TC08_verifyProductQuantities() {
        List<Integer> expectedQuantities =
                Arrays.asList(1, 1);

        Assert.assertEquals(
                checkoutStepTwoAction.getProductQuantities(),
                expectedQuantities
        );
    }

    // TC09: Verify product order
    @Test
    public void TC09_verifyProductOrder() {
        List<String> names =
                checkoutStepTwoAction.getProductNames();

        Assert.assertEquals(names.get(0), product1);
        Assert.assertEquals(names.get(1), product2);
    }

    // ==================== TC10 - TC14: ORDER SUMMARY ====================

    // TC10: Verify Item Total
    @Test
    public void TC10_verifyItemTotal() {
        Assert.assertEquals(
                checkoutStepTwoAction.getItemTotal(),
                39.98,
                0.001
        );
    }

    // TC11: Verify Tax
    @Test
    public void TC11_verifyTax() {
        Assert.assertEquals(
                checkoutStepTwoAction.getTax(),
                3.20,
                0.001
        );
    }

    // TC12: Verify Grand Total
    @Test
    public void TC12_verifyGrandTotal() {
        Assert.assertEquals(
                checkoutStepTwoAction.getTotal(),
                43.18,
                0.001
        );
    }

    // TC13: Verify Item Total Calculation
    @Test
    public void TC13_verifyItemTotalCalculation() {

        List<Double> prices =
                checkoutStepTwoAction.getProductPrices();

        List<Integer> quantities =
                checkoutStepTwoAction.getProductQuantities();

        double expectedItemTotal = 0;

        for (int i = 0; i < prices.size(); i++) {
            expectedItemTotal += prices.get(i) * quantities.get(i);
        }

        Assert.assertEquals(
                checkoutStepTwoAction.getItemTotal(),
                expectedItemTotal,
                0.001
        );
    }

    // TC14: Verify Grand Total Calculation
    @Test
    public void TC14_verifyGrandTotalCalculation() {

        double itemTotal = checkoutStepTwoAction.getItemTotal();
        double tax = checkoutStepTwoAction.getTax();
        double total = checkoutStepTwoAction.getTotal();

        Assert.assertEquals(
                total,
                itemTotal + tax,
                0.001
        );
    }

    // ==================== TC15 - TC16: PAYMENT & SHIPPING ====================

    // TC15: Verify Payment Information
    @Test
    public void TC15_verifyPaymentInformation() {

        List<WebElement> information =
                driver.findElements(By.className("summary_value_label"));

        Assert.assertEquals(information.get(0).getText(), "SauceCard #31337");
    }

    // TC16: Verify Shipping Information
    @Test
    public void TC16_verifyShippingInformation() {

        List<WebElement> information =
                driver.findElements(By.className("summary_value_label"));

        Assert.assertEquals(information.size(), 2);

        Assert.assertEquals(
                information.get(1).getText(),
                "Free Pony Express Delivery!"
        );
    }

    // ==================== TC17 - TC19: BUTTONS & NAVIGATION ====================

    // TC17: Verify Finish button is displayed and enabled
    @Test
    public void TC17_verifyFinishButtonClickable() {

        WebElement finishButton =
                driver.findElement(CheckoutStepTwoUI.btnFinish);

        Assert.assertTrue(finishButton.isDisplayed());
        Assert.assertTrue(finishButton.isEnabled());
    }

    // TC18: Verify Cancel button returns to Inventory
    @Test
    public void TC18_clickCancelReturnToInventory() {

        checkoutStepTwoAction.clickCancel();

        wait.until(ExpectedConditions.urlContains("inventory.html"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html")
        );
    }

    // TC19: Verify Finish button navigates to Checkout Complete
    @Test
    public void TC19_clickFinishNavigateToCheckoutComplete() {

        checkoutStepTwoAction.clickFinish();

        wait.until(ExpectedConditions.urlContains("checkout-complete.html"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-complete.html")
        );
    }
}
