package Pageclass.IGeographicHeatMap;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BByLocation extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    //LOCATORS
    private final By ByLocationWrapper = By.xpath("//span[normalize-space()='By Location']");

    // CONSTRUCTOR
    public BByLocation(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    // METHOD FOR BY LOCATION
    public void createByLocation() throws InterruptedException {

        Thread.sleep(3000);
        util.click(ByLocationWrapper);
        Thread.sleep(5000);
    }
}