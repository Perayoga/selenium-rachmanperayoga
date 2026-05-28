package com.juaracoding.rachmanperayoga.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Inventory {
    @SuppressWarnings("unused")
    private WebDriver driver;

    public Inventory(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    private WebElement addToCartButton;

    @FindBy(id = "remove-sauce-labs-backpack")
    private WebElement removeButton;

    @FindBy(className = "shopping_cart_badge")
    private WebElement shoppingCartBadge;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartLink;

    public String getPageTitle() {
        return pageTitle.getText();
    }

    public void clickAddToCart() {
        addToCartButton.click();
    }

    public String getCartBadgeText() {
        return shoppingCartBadge.getText();
    }

    public String getButtonText() {
        return removeButton.getText();
    }

    public void goToCart() {
        cartLink.click();
    }
}