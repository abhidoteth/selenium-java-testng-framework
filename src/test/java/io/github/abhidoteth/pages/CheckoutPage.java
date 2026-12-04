package io.github.abhidoteth.pages;

import java.math.BigDecimal;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Covers both checkout steps: "Your Information" and "Overview", then the "Complete" page. */
public class CheckoutPage extends BasePage {

    private static final By FIRST_NAME = dataTest("firstName");
    private static final By LAST_NAME = dataTest("lastName");
    private static final By POSTAL_CODE = dataTest("postalCode");
    private static final By CONTINUE = dataTest("continue");
    private static final By ERROR = dataTest("error");
    private static final By SUBTOTAL = dataTest("subtotal-label");
    private static final By TAX = dataTest("tax-label");
    private static final By TOTAL = dataTest("total-label");
    private static final By FINISH = dataTest("finish");
    private static final By COMPLETE = dataTest("complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage fillIn(String first, String last, String postalCode) {
        type(FIRST_NAME, first);
        type(LAST_NAME, last);
        type(POSTAL_CODE, postalCode);
        click(CONTINUE);
        return this;
    }

    /** What the last-name field holds after typing: used to catch a field that drops input. */
    public String lastNameValue() {
        return visible(LAST_NAME).getAttribute("value");
    }

    public String error() {
        return text(ERROR);
    }

    /** "Item total: $29.99" -> 29.99 */
    private BigDecimal amount(By label) {
        String value = text(label);
        return new BigDecimal(value.substring(value.indexOf('$') + 1));
    }

    public BigDecimal subtotal() {
        return amount(SUBTOTAL);
    }

    public BigDecimal tax() {
        return amount(TAX);
    }

    public BigDecimal total() {
        return amount(TOTAL);
    }

    public CheckoutPage finish() {
        click(FINISH);
        return this;
    }

    public String completeHeader() {
        return text(COMPLETE);
    }
}
