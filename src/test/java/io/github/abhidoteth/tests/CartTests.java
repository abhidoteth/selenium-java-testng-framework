package io.github.abhidoteth.tests;

import static org.testng.Assert.assertEquals;

import java.util.List;

import org.testng.annotations.Test;

import io.github.abhidoteth.core.BaseTest;
import io.github.abhidoteth.core.Config;
import io.github.abhidoteth.pages.InventoryPage;

public class CartTests extends BaseTest {

    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT = "Sauce Labs Bike Light";

    @Test(groups = {"smoke", "cart"}, description = "Added items show in the badge and in the cart")
    public void addedItemsAppearInCart() {
        InventoryPage inventory = loginAs(Config.STANDARD_USER).add(BACKPACK).add(BIKE_LIGHT);
        assertEquals(inventory.cartCount(), 2, "badge count");
        assertEquals(inventory.openCart().names(), List.of(BACKPACK, BIKE_LIGHT), "items in cart");
    }

    @Test(groups = {"cart"}, description = "Removing an item updates the badge, and an empty cart hides it")
    public void removingItemsUpdatesBadge() {
        InventoryPage inventory = loginAs(Config.STANDARD_USER).add(BACKPACK).add(BIKE_LIGHT);
        inventory.remove(BACKPACK);
        assertEquals(inventory.cartCount(), 1, "badge after one removal");
        inventory.remove(BIKE_LIGHT);
        assertEquals(inventory.cartCount(), 0, "badge hidden when the cart is empty");
    }

    @Test(groups = {"cart"}, description = "The cart survives a page reload")
    public void cartSurvivesReload() {
        loginAs(Config.STANDARD_USER).add(BACKPACK);
        driver().navigate().refresh();
        assertEquals(new InventoryPage(driver()).cartCount(), 1, "badge after reload");
    }
}
