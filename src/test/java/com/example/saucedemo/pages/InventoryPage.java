package com.example.saucedemo.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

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

    public List<WebElement> getAllInventoryItems() {
        return driver.findElements(By.cssSelector(".inventory_item"));
    }

    public void selectItem(WebElement webElement) {
        webElement.findElement(By.cssSelector(".inventory_item_name")).click();
    }
}
