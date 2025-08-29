package com.airline.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ReservePage {
    private final WebDriver driver;
    private final By chooseButton = By.cssSelector("input[value='Choose This Flight']");

    public ReservePage(WebDriver driver){ this.driver = driver; }
    public void chooseFirstFlight(){ driver.findElement(chooseButton).click(); }
}
