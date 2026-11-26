
package feature.inventory;

import action.InventoryAction;
import action.LoginAction;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import utils.Hook;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InventoryTest extends Hook {

    private LoginAction loginAction;
    private InventoryAction inventoryAction;

    // Đăng nhập trước mỗi test case
    @BeforeMethod
    public void loginToInventory() {

        loginAction = new LoginAction(driver);

        loginAction.login(
                "standard_user",
                "secret_sauce"
        );

        // Kiểm tra URL sau khi đăng nhập
        System.out.println("URL sau login: " + driver.getCurrentUrl());

        // Kiểm tra tiêu đề trang
        System.out.println("Page title: " + driver.getTitle());

        // Kiểm tra lỗi đăng nhập
        System.out.println(
                "Current URL: " + driver.getCurrentUrl()
        );

        inventoryAction = new InventoryAction(driver);

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Đăng nhập không thành công hoặc chưa chuyển đến Inventory"
        );
    }
    // ===== 1. KIỂM TRA HIỂN THỊ INVENTORY =====

    @Test
    public void tc01_verifyInventoryPageTitle() {

        Assert.assertEquals(
                inventoryAction.getPageTitle(),
                "Products",
                "Tiêu đề màn hình không đúng"
        );
    }

    @Test
    public void tc02_verifyApplicationLogoDisplayed() {

        Assert.assertTrue(
                inventoryAction.isLogoDisplayed(),
                "Logo ứng dụng không hiển thị"
        );
    }

    @Test
    public void tc03_verifyProductCount() {

        Assert.assertEquals(
                inventoryAction.getProductCount(),
                6,
                "Số lượng sản phẩm không đúng"
        );
    }

    @Test
    public void tc04_verifyProductNamesNotEmpty() {

        List<String> names = inventoryAction.getProductNames();

        Assert.assertEquals(names.size(), 6);

        for (String name : names) {
            Assert.assertFalse(
                    name.isEmpty(),
                    "Tên sản phẩm đang bị trống"
            );
        }
    }

    @Test
    public void tc05_verifyProductPricesValid() {

        List<Double> prices = inventoryAction.getProductPrices();

        Assert.assertEquals(prices.size(), 6);

        for (Double price : prices) {
            Assert.assertTrue(
                    price > 0,
                    "Giá sản phẩm phải lớn hơn 0"
            );
        }
    }

    @Test
    public void tc06_verifyProductImagesDisplayed() {

        Assert.assertTrue(
                inventoryAction.areAllProductImagesDisplayed(),
                "Có ảnh sản phẩm không hiển thị"
        );
    }

    @Test
    public void tc07_verifyProductDescriptionsDisplayed() {

        Assert.assertEquals(
                inventoryAction.getProductDescriptionCount(),
                6,
                "Số lượng mô tả sản phẩm không đúng"
        );
    }

    // ===== 2. KIỂM TRA SẮP XẾP SẢN PHẨM =====

    @Test
    public void tc08_sortProductsNameAZ() {

        inventoryAction.sortProducts("az");

        List<String> actual = inventoryAction.getProductNames();

        List<String> expected = new ArrayList<>(actual);
        Collections.sort(expected);

        Assert.assertEquals(
                actual,
                expected,
                "Sản phẩm chưa được sắp xếp A-Z"
        );
    }

    @Test
    public void tc09_sortProductsNameZA() {

        inventoryAction.sortProducts("za");

        List<String> actual = inventoryAction.getProductNames();

        List<String> expected = new ArrayList<>(actual);
        expected.sort(Collections.reverseOrder());

        Assert.assertEquals(
                actual,
                expected,
                "Sản phẩm chưa được sắp xếp Z-A"
        );
    }

    @Test
    public void tc10_sortProductsPriceLowToHigh() {

        inventoryAction.sortProducts("lohi");

        List<Double> actual = inventoryAction.getProductPrices();

        List<Double> expected = new ArrayList<>(actual);
        Collections.sort(expected);

        Assert.assertEquals(
                actual,
                expected,
                "Giá sản phẩm chưa được sắp xếp thấp đến cao"
        );
    }

    @Test
    public void tc11_sortProductsPriceHighToLow() {

        inventoryAction.sortProducts("hilo");

        List<Double> actual = inventoryAction.getProductPrices();

        List<Double> expected = new ArrayList<>(actual);
        expected.sort(Collections.reverseOrder());

        Assert.assertEquals(
                actual,
                expected,
                "Giá sản phẩm chưa được sắp xếp cao đến thấp"
        );
    }

    // ===== 3. KIỂM TRA ADD TO CART =====

    @Test
    public void tc12_addOneProductToCart() {

        String productName =
                inventoryAction.getProductNames().get(0);

        inventoryAction.addProductToCart(productName);

        Assert.assertEquals(
                inventoryAction.getCartBadgeCount(),
                1,
                "Số lượng sản phẩm trong giỏ không đúng"
        );
    }

    @Test
    public void tc13_addMultipleProductsToCart() {

        List<String> names = inventoryAction.getProductNames();

        inventoryAction.addProductToCart(names.get(0));
        inventoryAction.addProductToCart(names.get(1));
        inventoryAction.addProductToCart(names.get(2));

        Assert.assertEquals(
                inventoryAction.getCartBadgeCount(),
                3,
                "Không thêm đủ sản phẩm vào giỏ hàng"
        );
    }

    @Test
    public void tc14_verifyAddToCartButtonChangesToRemove() {

        String productName =
                inventoryAction.getProductNames().get(0);

        inventoryAction.addProductToCart(productName);

        Assert.assertEquals(
                inventoryAction.getProductButtonText(productName),
                "Remove",
                "Nút chưa chuyển thành Remove"
        );
    }

    // ===== 4. KIỂM TRA REMOVE FROM CART =====

    @Test
    public void tc15_removeProductFromCart() {

        String productName =
                inventoryAction.getProductNames().get(0);

        inventoryAction.addProductToCart(productName);
        inventoryAction.removeProductFromCart(productName);

        Assert.assertEquals(
                inventoryAction.getCartBadgeCount(),
                0,
                "Sản phẩm chưa được xóa khỏi giỏ hàng"
        );
    }

    @Test
    public void tc16_removeOneProductFromMultipleProducts() {

        List<String> names = inventoryAction.getProductNames();

        inventoryAction.addProductToCart(names.get(0));
        inventoryAction.addProductToCart(names.get(1));

        inventoryAction.removeProductFromCart(names.get(0));

        Assert.assertEquals(
                inventoryAction.getCartBadgeCount(),
                1,
                "Số lượng sản phẩm sau khi xóa không đúng"
        );
    }

    @Test
    public void tc17_verifyRemoveButtonChangesToAddToCart() {

        String productName =
                inventoryAction.getProductNames().get(0);

        inventoryAction.addProductToCart(productName);
        inventoryAction.removeProductFromCart(productName);

        Assert.assertEquals(
                inventoryAction.getProductButtonText(productName),
                "Add to cart",
                "Nút chưa chuyển về Add to cart"
        );
    }

    @Test
    public void tc18_verifyCartBadgeDisappearsAfterRemoveAll() {

        String productName =
                inventoryAction.getProductNames().get(0);

        inventoryAction.addProductToCart(productName);
        inventoryAction.removeProductFromCart(productName);

        Assert.assertFalse(
                inventoryAction.isCartBadgeDisplayed(),
                "Cart badge vẫn hiển thị khi giỏ hàng trống"
        );
    }

    // ===== 5. KIỂM TRA SHOPPING CART =====

    @Test
    public void tc19_verifyShoppingCartIconDisplayed() {

        Assert.assertTrue(
                driver.findElement(
                        ui.InventoryUI.shoppingCart
                ).isDisplayed(),
                "Biểu tượng giỏ hàng không hiển thị"
        );
    }

    @Test
    public void tc20_clickShoppingCartNavigatesToCartPage() {

        inventoryAction.clickShoppingCart();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/cart.html"),
                "Không điều hướng đến màn hình Your Cart"
        );
    }
}
