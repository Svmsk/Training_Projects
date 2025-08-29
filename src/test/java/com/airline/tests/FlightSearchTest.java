package com.airline.tests;

import com.airline.pages.HomePage;
import com.airline.pages.PurchasePage;
import com.airline.pages.ReservePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlightSearchTest extends TestBase {

    @Test
    public void bookFlightHappyPath() {
        HomePage home = new HomePage(driver);
        ReservePage reserve = new ReservePage(driver);
        PurchasePage purchase = new PurchasePage(driver);

        home.open(BASE_URL);
        home.selectFrom("Paris");
        home.selectTo("London");
        home.clickFind();

        reserve.chooseFirstFlight();

        purchase.fillAndPurchase("Test User");

        String pageSource = driver.getPageSource();
        Assert.assertTrue(pageSource.contains("Thank you for your purchase") || pageSource.contains("Your flight from"),
                "Confirmation text not found");
    }
}
