package com.example.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryItemPage extends BasePage {

    private final By itemContainer = By.id("inventory_item_container");
    private final By addToCartButton = By.id("add-to-cart");
    private By cartBadge;
    private final By removeButton = By.id("remove");
    private final By itemName = By.cssSelector("div[data-test='inventory-item-name']");

    public InventoryItemPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return visible(itemContainer).isDisplayed();
    }

    public void addToCart() {
        clickable(addToCartButton).click();
    }

    public boolean isCartBadgeDisplayed() {
        cartBadge = By.cssSelector("span[data-test='shopping-cart-badge']");
        cartBadge = driver.findElement(cartBadge).isDisplayed() ? cartBadge : null;
        
        return visible(cartBadge).isDisplayed();
    }

    public int getCartBadgeCount() {
        return Integer.parseInt(visible(cartBadge).getText());
    }

    public boolean isRemoveButtonDisplayed() {
        return visible(removeButton).isDisplayed();
    }

    public String getItemName() {
        return visible(itemName).getText();
    }
}
