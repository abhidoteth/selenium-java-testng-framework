package io.github.abhidoteth.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.abhidoteth.core.BaseTest;
import io.github.abhidoteth.core.Config;
import io.github.abhidoteth.pages.InventoryPage;
import io.github.abhidoteth.pages.LoginPage;

public class LoginTests extends BaseTest {

    @Test(groups = {"smoke", "login"}, description = "A valid user lands on the product list")
    public void validLoginShowsProducts() {
        InventoryPage inventory = loginAs(Config.STANDARD_USER);
        assertEquals(inventory.names().size(), 6, "product count");
    }

    @DataProvider(name = "badLogins", parallel = true)
    public Object[][] badLogins() {
        return new Object[][] {
            {Config.LOCKED_OUT_USER, Config.PASSWORD, "Epic sadface: Sorry, this user has been locked out."},
            {Config.STANDARD_USER, "wrong_password", "Epic sadface: Username and password do not match any user in this service"},
            {"unknown_user", Config.PASSWORD, "Epic sadface: Username and password do not match any user in this service"},
            {"", Config.PASSWORD, "Epic sadface: Username is required"},
            {Config.STANDARD_USER, "", "Epic sadface: Password is required"},
        };
    }

    @Test(dataProvider = "badLogins", groups = {"login", "negative"},
          description = "Bad logins are refused with the right message and the user stays on the login page")
    public void badLoginIsRefused(String user, String password, String expectedError) {
        LoginPage login = new LoginPage(driver()).submit(user, password);
        assertEquals(login.error(), expectedError);
        assertTrue(login.isOpen(), "still on the login page");
    }

    @Test(groups = {"login"}, description = "Logout returns to login and the product page is closed again")
    public void logoutEndsTheSession() {
        LoginPage login = loginAs(Config.STANDARD_USER).logout();
        assertTrue(login.isOpen(), "back on the login page");

        driver().get(Config.BASE_URL + "/inventory.html");
        assertTrue(login.error().contains("You can only access '/inventory.html' when you are logged in"),
                "direct URL to the product page is blocked after logout");
    }
}
