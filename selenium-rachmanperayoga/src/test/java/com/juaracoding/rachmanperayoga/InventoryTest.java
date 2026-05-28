package com.juaracoding.rachmanperayoga;

import com.juaracoding.rachmanperayoga.pages.Inventory;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class InventoryTest extends BaseTest {
    private Inventory inventoryPage;

    @BeforeClass
    public void setUp() {
        // Browser is already on inventory page after LoginTest ran in the same suite
        inventoryPage = new Inventory(driver);
    }

    @Test(priority = 1)
    public void testAddToCart_TC_INV_003() {
        Assert.assertEquals(inventoryPage.getPageTitle(), "Products");

        inventoryPage.clickAddToCart();

        Assert.assertEquals(inventoryPage.getCartBadgeText(), "1");
        Assert.assertEquals(inventoryPage.getButtonText(), "Remove");

        inventoryPage.goToCart();
    }
}