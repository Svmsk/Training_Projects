package com.airline.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class HomePage {
    private final WebDriver driver;
    private final By fromPort = By.name("fromPort");
    private final By toPort = By.name("toPort");
    private final By findFlights = By.cssSelector("input[type='submit']");

    public HomePage(WebDriver driver){ this.driver = driver; }

    public void open(String baseUrl){ driver.get(baseUrl); }
    public void selectFrom(String city){ new Select(driver.findElement(fromPort)).selectByVisibleText(city); }
    public void selectTo(String city){ new Select(driver.findElement(toPort)).selectByVisibleText(city); }
    public void clickFind(){ driver.findElement(findFlights).click(); }
}
