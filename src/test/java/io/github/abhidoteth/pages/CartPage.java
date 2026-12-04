package io.github.abhidoteth.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CartPage extends BasePage {

    private static final By LIST = dataTest("cart-list");
    private static final By NAMES = dataTest("inventory-item-name");
    private static final By CHECKOUT = dataTest("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    CartPage waitUntilLoaded() {
        visible(LIST);
        return this;
    }

    public List<String> names() {
        return all(NAMES).stream().map(WebElement::getText).toList();
    }

    public CheckoutPage checkout() {
        click(CHECKOUT);
        return new CheckoutPage(driver);
    }
}
