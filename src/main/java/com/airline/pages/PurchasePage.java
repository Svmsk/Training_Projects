package com.airline.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class PurchasePage {
    private final WebDriver driver;
    private final By name = By.id("inputName");
    private final By address = By.id("address");
    private final By city = By.id("city");
    private final By state = By.id("state");
    private final By zipCode = By.id("zipCode");
    private final By cardType = By.id("cardType");
    private final By creditCardNumber = By.id("creditCardNumber");
    private final By nameOnCard = By.id("nameOnCard");
    private final By purchase = By.cssSelector("input[type='submit']");

    public PurchasePage(WebDriver driver){ this.driver = driver; }

    public void fillAndPurchase(String fullName){
        driver.findElement(name).sendKeys(fullName);
        driver.findElement(address).sendKeys("Test Street");
        driver.findElement(city).sendKeys("Test City");
        driver.findElement(state).sendKeys("TS");
        driver.findElement(zipCode).sendKeys("12345");
        new Select(driver.findElement(cardType)).selectByVisibleText("Visa");
        driver.findElement(creditCardNumber).sendKeys("4111111111111111");
        driver.findElement(nameOnCard).sendKeys(fullName);
        driver.findElement(purchase).click();
    }
}
