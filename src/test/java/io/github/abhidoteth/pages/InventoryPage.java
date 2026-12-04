package io.github.abhidoteth.pages;

import java.math.BigDecimal;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class InventoryPage extends BasePage {

    private static final By LIST = dataTest("inventory-list");
    private static final By NAMES = dataTest("inventory-item-name");
    private static final By PRICES = dataTest("inventory-item-price");
    private static final By IMAGES = By.cssSelector(".inventory_item img");
    private static final By SORT = dataTest("product-sort-container");
    private static final By BADGE = dataTest("shopping-cart-badge");
    private static final By CART = dataTest("shopping-cart-link");
    private static final By MENU = By.id("react-burger-menu-btn");
    private static final By LOGOUT = dataTest("logout-sidebar-link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    InventoryPage waitUntilLoaded() {
        visible(LIST);
        return this;
    }

    /** "Sauce Labs Backpack" -> add-to-cart-sauce-labs-backpack */
    private static String slug(String product) {
        return product.toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
    }

    public InventoryPage add(String product) {
        click(dataTest("add-to-cart-" + slug(product)));
        return this;
    }

    public InventoryPage remove(String product) {
        click(dataTest("remove-" + slug(product)));
        return this;
    }

    /** 0 when the badge is not shown (empty cart). */
    public int cartCount() {
        return isShown(BADGE) ? Integer.parseInt(text(BADGE)) : 0;
    }

    public InventoryPage sortBy(String visibleText) {
        new Select(visible(SORT)).selectByVisibleText(visibleText);
        return this;
    }

    public List<String> names() {
        return all(NAMES).stream().map(WebElement::getText).toList();
    }

    public List<BigDecimal> prices() {
        return all(PRICES).stream().map(e -> new BigDecimal(e.getText().replace("$", ""))).toList();
    }

    public List<String> imageSources() {
        return all(IMAGES).stream().map(e -> e.getAttribute("src")).toList();
    }

    public CartPage openCart() {
        click(CART);
        return new CartPage(driver).waitUntilLoaded();
    }

    public LoginPage logout() {
        click(MENU);
        click(LOGOUT);
        return new LoginPage(driver);
    }
}
