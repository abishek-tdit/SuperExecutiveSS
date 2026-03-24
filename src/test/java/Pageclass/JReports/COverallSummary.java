package Pageclass.JReports;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class COverallSummary extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS

    private final By overallSummaryWrapper = By.xpath("//span[normalize-space()='Overall Summary']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By selectedFlowDropdown = By.xpath("//span[contains(@aria-label,'Select')]");
    private final By selectedFlowFromDropdown = By.xpath("//span[normalize-space()='By District']");

    private final By districtNameDropdown = By.xpath("//label[normalize-space()='District']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectDistrictFromDropdown = By.xpath("//span[normalize-space()='Ishbiliyah']");

    private final By zoneDropdown = By.xpath("//label[normalize-space()='Zone']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectZoneFromDropdown = By.xpath("//span[normalize-space()='Ishbilliyah Zone1']");

    // CONSTRUCTOR
    public COverallSummary(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD FOR OVERALL SUMMARY
    public void createOverallSummary() throws InterruptedException {

        Thread.sleep(3000);
        util.click(overallSummaryWrapper);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionDropdown);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        util.click(cityDropdown);
        util.delay();
        util.click(selectCityFromDropdown);

        util.click(selectedFlowDropdown);
        util.delay();
        util.click(selectedFlowFromDropdown);

        util.click(districtNameDropdown);
        util.delay();
        util.click(selectDistrictFromDropdown);

        util.click(zoneDropdown);
        util.delay();
        util.click(selectZoneFromDropdown);
    }
}