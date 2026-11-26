
package ui;

import org.openqa.selenium.By;

public class CartUI {

    // ===== THÔNG TIN MÀN HÌNH =====

    // Tiêu đề màn hình
    public static By pageTitle =
            By.className("title");

    // ===== DANH SÁCH SẢN PHẨM TRONG GIỎ =====

    // Danh sách sản phẩm
    public static By cartItems =
            By.className("cart_item");

    // Tên sản phẩm
    public static By productNames =
            By.className("inventory_item_name");

    // Mô tả sản phẩm
    public static By productDescriptions =
            By.className("inventory_item_desc");

    // Giá sản phẩm
    public static By productPrices =
            By.className("inventory_item_price");

    // Số lượng sản phẩm
    public static By productQuantities =
            By.className("cart_quantity");

    // Nút Remove
    public static By btnRemove =
            By.className("cart_button");

    // ===== CÁC NÚT CHỨC NĂNG =====

    // Nút Continue Shopping
    public static By btnContinueShopping =
            By.id("continue-shopping");

    // Nút Checkout
    public static By btnCheckout =
            By.id("checkout");
}
