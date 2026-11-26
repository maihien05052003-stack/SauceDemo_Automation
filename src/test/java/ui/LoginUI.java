package ui;
import org.openqa.selenium.By;

public class LoginUI {
    // Username
    public static By txtUsername = By.id("user-name");

    // Password
    public static By txtPassword = By.id("password");

    // Login button
    public static By btnLogin = By.id("login-button");

    // Error message
    public static By lblErrorMessage = By.cssSelector(
            "[data-test='error']"
    );

    // Error close button
    public static By btnErrorClose = By.cssSelector(
            ".error-button"
    );
}
