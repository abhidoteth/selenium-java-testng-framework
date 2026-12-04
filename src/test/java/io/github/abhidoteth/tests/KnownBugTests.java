package io.github.abhidoteth.tests;

import static org.testng.Assert.assertEquals;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;

import org.testng.annotations.Test;

import io.github.abhidoteth.core.BaseTest;
import io.github.abhidoteth.core.Config;
import io.github.abhidoteth.pages.CheckoutPage;
import io.github.abhidoteth.pages.InventoryPage;

/**
 * saucedemo's "problem_user" has real bugs built in. These tests assert the CORRECT behaviour,
 * so each one FAILS while the bug is there. They are kept out of the main suite and run on their
 * own (known-bugs.xml), the same way a team keeps open defects visible without blocking every build.
 */
public class KnownBugTests extends BaseTest {

    @Test(groups = {"known-bug"}, description = "BUG-1: every product should have its own image")
    public void eachProductHasItsOwnImage() {
        List<String> images = loginAs(Config.PROBLEM_USER).imageSources();
        assertEquals(new HashSet<>(images).size(), images.size(), "distinct product images");
    }

    @Test(groups = {"known-bug"}, description = "BUG-2: Price (low to high) should sort the products")
    public void sortByPriceWorks() {
        InventoryPage inventory = loginAs(Config.PROBLEM_USER).sortBy("Price (low to high)");
        List<BigDecimal> prices = inventory.prices();
        assertEquals(prices, prices.stream().sorted().toList(), "prices sorted low to high");
    }

    @Test(groups = {"known-bug"}, description = "BUG-3: the Last Name field should keep what the user types")
    public void lastNameKeepsInput() {
        CheckoutPage checkout = loginAs(Config.PROBLEM_USER).add("Sauce Labs Backpack").openCart().checkout();
        checkout.fillIn("Test", "User", "400001");
        assertEquals(checkout.error(), "", "no validation error after filling every field");
    }
}
