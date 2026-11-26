
package ui;

import org.openqa.selenium.By;

public class CheckoutCompleteUI {

    // ===== THÔNG TIN MÀN HÌNH =====

    // Tiêu đề màn hình
    public static By pageTitle =
            By.className("title");

    // ===== THÔNG TIN ĐẶT HÀNG THÀNH CÔNG =====

    // Hình ảnh xác nhận đặt hàng
    public static By completeHeader =
            By.className("complete-header");

    // Nội dung thông báo
    public static By completeText =
            By.className("complete-text");

    // Hình ảnh xe đẩy
    public static By ponyExpressImage =
            By.className("pony_express");

    // ===== BUTTON =====

    // Nút Back Home
    public static By btnBackHome =
            By.id("back-to-products");

}