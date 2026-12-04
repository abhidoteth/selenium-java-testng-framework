package io.github.abhidoteth.tests;

import static org.testng.Assert.assertEquals;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.testng.annotations.Test;

import io.github.abhidoteth.core.BaseTest;
import io.github.abhidoteth.core.Config;
import io.github.abhidoteth.pages.CheckoutPage;

public class CheckoutTests extends BaseTest {

    private static final String BACKPACK = "Sauce Labs Backpack";   // $29.99
    private static final String ONESIE = "Sauce Labs Onesie";       // $7.99
    private static final BigDecimal TAX_RATE = new BigDecimal("0.08");

    private CheckoutPage startCheckout() {
        return loginAs(Config.STANDARD_USER).add(BACKPACK).add(ONESIE).openCart().checkout();
    }

    @Test(groups = {"smoke", "checkout"}, description = "A full order goes through and shows the thank-you page")
    public void placeOrderEndToEnd() {
        CheckoutPage checkout = startCheckout().fillIn("Test", "User", "400001").finish();
        assertEquals(checkout.completeHeader(), "Thank you for your order!");
    }

    @Test(groups = {"checkout"}, description = "Item total, 8% tax and total add up to the cent")
    public void orderTotalsAddUp() {
        CheckoutPage checkout = startCheckout().fillIn("Test", "User", "400001");

        BigDecimal expectedSubtotal = new BigDecimal("29.99").add(new BigDecimal("7.99"));
        BigDecimal expectedTax = expectedSubtotal.multiply(TAX_RATE).setScale(2, RoundingMode.HALF_UP);

        assertEquals(checkout.subtotal(), expectedSubtotal, "item total");
        assertEquals(checkout.tax(), expectedTax, "tax");
        assertEquals(checkout.total(), expectedSubtotal.add(expectedTax), "total = item total + tax");
    }

    @Test(groups = {"checkout", "negative"}, description = "Each required field is checked, in order")
    public void requiredFieldsAreChecked() {
        CheckoutPage checkout = startCheckout();
        assertEquals(checkout.fillIn("", "User", "400001").error(), "Error: First Name is required");
        assertEquals(checkout.fillIn("Test", "", "400001").error(), "Error: Last Name is required");
        assertEquals(checkout.fillIn("Test", "User", "").error(), "Error: Postal Code is required");
    }
}
