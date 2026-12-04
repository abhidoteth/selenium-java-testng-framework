package io.github.abhidoteth.tests;

import static org.testng.Assert.assertEquals;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

import org.testng.annotations.Test;

import io.github.abhidoteth.core.BaseTest;
import io.github.abhidoteth.core.Config;
import io.github.abhidoteth.pages.InventoryPage;

/** Checks the real order on screen against a sorted copy, not against a hard-coded list. */
public class SortTests extends BaseTest {

    @Test(groups = {"sort"}, description = "Price (low to high) sorts every product by price")
    public void sortByPriceLowToHigh() {
        InventoryPage inventory = loginAs(Config.STANDARD_USER).sortBy("Price (low to high)");
        List<BigDecimal> prices = inventory.prices();
        assertEquals(prices, prices.stream().sorted().toList());
    }

    @Test(groups = {"sort"}, description = "Price (high to low) sorts every product by price, highest first")
    public void sortByPriceHighToLow() {
        InventoryPage inventory = loginAs(Config.STANDARD_USER).sortBy("Price (high to low)");
        List<BigDecimal> prices = inventory.prices();
        assertEquals(prices, prices.stream().sorted(Comparator.reverseOrder()).toList());
    }

    @Test(groups = {"sort"}, description = "Name (Z to A) sorts every product by name, reversed")
    public void sortByNameZtoA() {
        InventoryPage inventory = loginAs(Config.STANDARD_USER).sortBy("Name (Z to A)");
        List<String> names = inventory.names();
        assertEquals(names, names.stream().sorted(Comparator.reverseOrder()).toList());
    }
}
