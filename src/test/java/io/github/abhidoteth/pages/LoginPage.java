package io.github.abhidoteth.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private static final By USERNAME = dataTest("username");
    private static final By PASSWORD = dataTest("password");
    private static final By LOGIN = dataTest("login-button");
    private static final By ERROR = dataTest("error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage submit(String user, String password) {
        type(USERNAME, user);
        type(PASSWORD, password);
        click(LOGIN);
        return this;
    }

    public InventoryPage loginAs(String user, String password) {
        submit(user, password);
        return new InventoryPage(driver).waitUntilLoaded();
    }

    public String error() {
        return text(ERROR);
    }

    public boolean isOpen() {
        return isShown(LOGIN);
    }
}
