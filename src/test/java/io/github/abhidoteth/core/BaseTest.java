package io.github.abhidoteth.core;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import io.github.abhidoteth.pages.InventoryPage;
import io.github.abhidoteth.pages.LoginPage;

/** Every test gets a fresh browser and closes it afterwards, so no test depends on another. */
@Listeners(FailureListener.class)
public abstract class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void openBrowser() {
        DriverFactory.start().get(Config.BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        DriverFactory.quit();
    }

    /** The browser of the current test thread. Never a shared field: tests run in parallel. */
    protected WebDriver driver() {
        return DriverFactory.get();
    }

    protected InventoryPage loginAs(String user) {
        return new LoginPage(driver()).loginAs(user, Config.PASSWORD);
    }
}
