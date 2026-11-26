
package ui;

import org.openqa.selenium.By;

public class CheckoutStepTwoUI {

    // ===== THÔNG TIN MÀN HÌNH =====

    public static By pageTitle =
            By.className("title");

    // ===== DANH SÁCH SẢN PHẨM =====

    public static By cartItems =
            By.className("cart_item");

    public static By productNames =
            By.className("inventory_item_name");

    public static By productDescriptions =
            By.className("inventory_item_desc");

    public static By productPrices =
            By.className("inventory_item_price");

    public static By productQuantities =
            By.className("cart_quantity");

    // ===== THÔNG TIN THANH TOÁN =====

    public static By itemTotal =
            By.className("summary_subtotal_label");

    public static By tax =
            By.className("summary_tax_label");

    public static By total =
            By.className("summary_total_label");

    // ===== BUTTON =====

    public static By btnFinish =
            By.id("finish");

    public static By btnCancel =
            By.id("cancel");
}
