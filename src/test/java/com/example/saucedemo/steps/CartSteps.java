package com.example.saucedemo.steps;

import static org.junit.Assert.assertTrue;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.example.saucedemo.pages.InventoryItemPage;
import com.example.saucedemo.pages.InventoryPage;
import com.example.saucedemo.support.DriverManager;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CartSteps {
    
    private InventoryPage inventoryPage;
    private InventoryItemPage inventoryItemPage;

    @When("the user selects the highest priced item")
    public void selectHighestPricedItem() {
        inventoryPage = new InventoryPage(DriverManager.getDriver());

        List<WebElement> items = inventoryPage.getAllInventoryItems();
        items.sort((item1, item2) -> {
            String priceText1 = item1.findElement(By.cssSelector(".inventory_item_price")).getText().replace("$", "");
            String priceText2 = item2.findElement(By.cssSelector(".inventory_item_price")).getText().replace("$", "");
            double price1 = Double.parseDouble(priceText1);
            double price2 = Double.parseDouble(priceText2);
            return Double.compare(price2, price1); // Sort in descending order
        });

        inventoryPage.selectItem(items.get(0)); // Select the highest priced item
    }

    @And("the user is on the inventory item page")
    public void verifyInventoryPage() {
        inventoryItemPage = new InventoryItemPage(DriverManager.getDriver());
        assertTrue("User should be on the inventory item page", inventoryItemPage.isDisplayed());
    }

    @And("the user adds the selected item to the cart")
    public void addSelectedItemToCart() {
        
        inventoryItemPage.addToCart();
    }

    @Then("the selected item is in the cart")
    public void verifyItemInCart() {

        assertTrue("Cart badge should be displayed", inventoryItemPage.isCartBadgeDisplayed());
        assertTrue("Cart badge count should be greater than 0", inventoryItemPage.getCartBadgeCount() > 0);
        assertTrue("Remove button should be displayed", inventoryItemPage.isRemoveButtonDisplayed());
    }

    @And("the selected inventory item name is {string}")
    public void verifyItemName(String expectedItemName) {

        String actualItemName = inventoryItemPage.getItemName();
        assertTrue("Expected item name: " + expectedItemName + ", but got: " + actualItemName, actualItemName.equals(expectedItemName));
        assertTrue("Item name should be " + expectedItemName, inventoryItemPage.getItemName().equals(expectedItemName));
    }
    
}
