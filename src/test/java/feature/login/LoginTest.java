package feature.login;
import action.LoginAction;
import org.testng.annotations.BeforeMethod;
import utils.Hook;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends Hook{
    LoginAction loginAction;
    @BeforeMethod
    public void setLoginAction() {
        loginAction = new LoginAction(driver);
    }

    // TC01: Đăng nhập thành công với tài khoản hợp lệ
    @Test
    public void inputValidUsernameAndPassword() {

        loginAction.enterUsername("standard_user");
        loginAction.enterPassword("secret_sauce");
        loginAction.clickLogin();

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Login failed: Inventory page is not displayed"
        );
    }

    // TC02: Nhập username hợp lệ và password không hợp lệ
    @Test
    public void inputValidUsernameAndInvalidPassword() {

        loginAction.enterUsername("standard_user");
        loginAction.enterPassword("wrong_password");
        loginAction.clickLogin();

        Assert.assertTrue(
                loginAction.isErrorMessageDisplayed(),
                "Error message is not displayed"
        );

        Assert.assertEquals(
                loginAction.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service"
        );
    }

    // TC03: Nhập username không hợp lệ và password hợp lệ
    @Test
    public void inputInvalidUsernameAndValidPassword() {

        loginAction.enterUsername("invalid_user");
        loginAction.enterPassword("secret_sauce");
        loginAction.clickLogin();

        Assert.assertTrue(loginAction.isErrorMessageDisplayed());

        Assert.assertEquals(
                loginAction.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service"
        );
    }

    // TC04: Nhập username và password đều không hợp lệ
    @Test
    public void inputInvalidUsernameAndInvalidPassword() {

        loginAction.enterUsername("wrong_user");
        loginAction.enterPassword("wrong_password");
        loginAction.clickLogin();

        Assert.assertTrue(loginAction.isErrorMessageDisplayed());

        Assert.assertEquals(
                loginAction.getErrorMessage(),
                "Epic sadface: Username and password do not match any user in this service"
        );
    }

    // TC05: Để trống username
    @Test
    public void inputEmptyUsername() {

        loginAction.enterUsername("");
        loginAction.enterPassword("secret_sauce");
        loginAction.clickLogin();

        Assert.assertTrue(loginAction.isErrorMessageDisplayed());

        Assert.assertEquals(
                loginAction.getErrorMessage(),
                "Epic sadface: Username is required"
        );
    }

    // TC06: Để trống password
    @Test
    public void inputEmptyPassword() {

        loginAction.enterUsername("standard_user");
        loginAction.enterPassword("");
        loginAction.clickLogin();

        Assert.assertTrue(loginAction.isErrorMessageDisplayed());

        Assert.assertEquals(
                loginAction.getErrorMessage(),
                "Epic sadface: Password is required"
        );
    }

    // TC07: Đăng nhập bằng tài khoản bị khóa
    @Test
    public void loginWithLockedOutUser() {

        loginAction.enterUsername("locked_out_user");
        loginAction.enterPassword("secret_sauce");
        loginAction.clickLogin();

        Assert.assertTrue(loginAction.isErrorMessageDisplayed());

        Assert.assertEquals(
                loginAction.getErrorMessage(),
                "Epic sadface: Sorry, this user has been locked out."
        );
    }
}
