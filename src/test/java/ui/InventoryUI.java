
package ui;

import org.openqa.selenium.By;

public class InventoryUI {

    // ===== THÔNG TIN MÀN HÌNH =====

    // Logo ứng dụng
    public static By appLogo =
            By.className("app_logo");

    // Tiêu đề màn hình
    public static By pageTitle =
            By.className("title");

    // ===== DANH SÁCH SẢN PHẨM =====

    // Danh sách sản phẩm
    public static By inventoryItems =
            By.className("inventory_item");

    // Tên sản phẩm
    public static By inventoryItemNames =
            By.className("inventory_item_name");

    // Mô tả sản phẩm
    public static By productDescriptions =
            By.className("inventory_item_desc");

    // Giá sản phẩm
    public static By inventoryItemPrices =
            By.className("inventory_item_price");

    // Ảnh sản phẩm
    public static By inventoryItemImages =
            By.cssSelector(".inventory_item img");

    // Các nút Add to cart / Remove
    public static By inventoryButtons =
            By.cssSelector(".inventory_item button.btn_inventory");

    // Nút Add to cart
    public static By btnAddToCart =
            By.xpath("//button[contains(@class,'btn_inventory') and normalize-space()='Add to cart']");

    // Nút Remove
    public static By btnRemove =
            By.xpath("//button[contains(@class,'btn_inventory') and normalize-space()='Remove']");

    // ===== SẮP XẾP SẢN PHẨM =====

    // Dropdown sắp xếp
    public static By sortDropdown =
            By.cssSelector("select.product_sort_container");

    // ===== GIỎ HÀNG =====

    // Biểu tượng giỏ hàng
    public static By shoppingCart =
            By.className("shopping_cart_link");

    // Số lượng sản phẩm trong giỏ
    public static By cartBadge =
            By.className("shopping_cart_badge");
}
