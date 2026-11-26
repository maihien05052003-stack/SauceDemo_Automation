
package ui;

import org.openqa.selenium.By;

public class CheckoutStepOneUI {

    // ===== THÔNG TIN MÀN HÌNH =====

    // Tiêu đề màn hình
    public static By pageTitle =
            By.className("title");

    // ===== THÔNG TIN KHÁCH HÀNG =====

    // First Name
    public static By txtFirstName =
            By.id("first-name");

    // Last Name
    public static By txtLastName =
            By.id("last-name");

    // Zip / Postal Code
    public static By txtPostalCode =
            By.id("postal-code");

    // ===== BUTTON =====

    // Nút Continue
    public static By btnContinue =
            By.id("continue");

    // Nút Cancel
    public static By btnCancel =
            By.id("cancel");

    // ===== THÔNG BÁO LỖI =====

    public static By lblErrorMessage =
            By.cssSelector("[data-test='error']");

    // Nút đóng thông báo lỗi
    public static By btnErrorClose =
            By.className("error-button");
}
