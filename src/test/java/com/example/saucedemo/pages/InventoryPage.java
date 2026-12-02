package com.example.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {
    private final By inventoryContainer = By.id("inventory_container");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return visible(inventoryContainer).isDisplayed();
    }

    public String getTitle() {
        return driver.findElement(By.cssSelector(".title")).getText();
    }
}
