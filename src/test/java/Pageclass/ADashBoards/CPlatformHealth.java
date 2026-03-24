package Pageclass.ADashBoards;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CPlatformHealth extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // PLATFORM HEALTH LOCATORS
    private final By platformHealthWrapper = By.xpath("//span[contains(normalize-space(),'Platform')]");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By clickStartDate = By.xpath("//input[@id='startDate']");
    private final By selectStartDate = By.xpath("//td[@aria-label='1']");
    private final By clickNextMonth = By.xpath("//input[@id='endDate']");
    private final By selectEndDate = By.xpath("//td[@aria-label='23']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    // CONSTRUCTOR
    public CPlatformHealth(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD FOR PLATFORM HEALTH
    public void createPlatformHealth() throws InterruptedException {
        Thread.sleep(3000);
        util.click(platformHealthWrapper);
        Thread.sleep(5000);
        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        util.click(cityDropdown);
        util.delay();
        util.click(selectCityFromDropdown);

        util.click(clickStartDate);
        util.delay();
        util.click(selectStartDate);
        util.delay();
        util.click(clickNextMonth);
        util.delay();
        util.click(selectEndDate);

        util.delay();
        util.click(clickApply);

    }
}




