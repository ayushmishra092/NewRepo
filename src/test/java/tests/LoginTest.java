package tests;

import base.BaseTest;
import pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    // Example with DataProvider from Excel
    @Test(dataProvider = "loginData", dataProviderClass = utils.DataProviderUtilsExcel.class)
    public void testValidLogin(String username, String password) {
        try {
            LoginPage loginPage = new LoginPage(getDriver()); // ✅ use ThreadLocal driver
            loginPage.enterUsername(username);
            loginPage.enterPassword(password);
            loginPage.clickLogin();
            // Example assertion

            String expectedTitle = "Dashboard";
            Assert.assertEquals(getDriver().getTitle(),expectedTitle,
                    "Login failed: Expected title to contain " + expectedTitle);

        } catch (Exception e) {
            // Let TestNG + ExtentListener handle failure logging
            Assert.fail("Exception occurred during login: " + e.getMessage());
        }
    }
}