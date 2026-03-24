package Pageclass.IGeographicHeatMap;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AByRequests extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS
    private final By GeographicHeatMapPackage = By.xpath("//span[normalize-space()='Geographic Heat Map']");
    private final By byRequestsWrapper = By.xpath("//span[normalize-space()='By Requests']");

    private final By startDateDropdown = By.xpath("//label[contains(normalize-space(),'Start Date')]/following::input[@type='text'][1]");
    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//label[contains(normalize-space(),'End Date')]/following::input[@type='text'][1]");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    // CONSTRUCTOR
    public AByRequests(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createByRequests() throws InterruptedException {

        Thread.sleep(3000);
        util.click(GeographicHeatMapPackage);
        Thread.sleep(3000);
        util.click(byRequestsWrapper);

        util.delay();
        util.click(startDateDropdown);
        util.click(clickPreviousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.delay();
        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);
        Thread.sleep(5000);
    }
}