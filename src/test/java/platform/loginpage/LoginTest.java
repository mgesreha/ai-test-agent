package platform.loginpage;

import org.testng.Assert;
import org.testng.annotations.Test;
import platform.InitTest;
import platform.pages.LoginPage;
import platform.pages.SecureAreaPage;

public class LoginTest extends InitTest {

    private static final String VALID_USERNAME = "tomsmith";
    private static final String VALID_PASSWORD = "SuperSecretPassword!";
    private static final String INVALID_USERNAME = "invalidUser";
    private static final String INVALID_PASSWORD = "invalidPassword";

    @Test(description = "Verify successful login with valid credentials")
    public void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(getPage());
        loginPage.navigate();

        SecureAreaPage secureAreaPage = loginPage
                .enterUsername(VALID_USERNAME)
                .enterPassword(VALID_PASSWORD)
                .clickLoginButtonAndExpectSuccess();

        Assert.assertTrue(secureAreaPage.isSuccessMessageVisible(), "Success message should be visible after login");
        Assert.assertTrue(secureAreaPage.getSuccessMessageText().contains("You logged into a secure area!"), "Success message text should confirm login");
    }

    @Test(description = "Verify error message is displayed for invalid username")
    public void testLoginWithInvalidUsername() {
        LoginPage loginPage = new LoginPage(getPage());
        loginPage.navigate();

        loginPage.enterUsername(INVALID_USERNAME)
                .enterPassword(VALID_PASSWORD)
                .clickLoginButton();

        Assert.assertTrue(loginPage.isErrorMessageVisible(), "Error message should be visible for invalid username");
        Assert.assertTrue(loginPage.getErrorMessageText().contains("Your username is invalid!"), "Error message should indicate invalid username");
    }

    @Test(description = "Verify error message is displayed for invalid password")
    public void testLoginWithInvalidPassword() {
        LoginPage loginPage = new LoginPage(getPage());
        loginPage.navigate();

        loginPage.enterUsername(VALID_USERNAME)
                .enterPassword(INVALID_PASSWORD)
                .clickLoginButton();

        Assert.assertTrue(loginPage.isErrorMessageVisible(), "Error message should be visible for invalid password");
        Assert.assertTrue(loginPage.getErrorMessageText().contains("Your password is invalid!"), "Error message should indicate invalid password");
    }
}
