package Pageclass.HMapViewer;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CMapByRequest extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // TOTAL REQUESTS LOCATORS
    private final By mapByRequestWrapper = By.xpath("//span[normalize-space()='Map By Request']");

    private final By startDateDropdown = By.xpath("//label[contains(normalize-space(),'Start Date')]/following::input[@type='text'][1]");
    //    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//label[contains(normalize-space(),'End Date')]/following::input[@type='text'][1]");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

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
    public CMapByRequest(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createMapByRequest() throws InterruptedException {

        Thread.sleep(3000);
        util.click(mapByRequestWrapper);
        Thread.sleep(6000);

        util.click(startDateDropdown);
//        util.click(clickPreviousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);
        Thread.sleep(5000);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);
        Thread.sleep(5000);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);
        Thread.sleep(5000);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionDropdown);
        Thread.sleep(5000);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);
        Thread.sleep(5000);

        util.click(cityDropdown);
        util.delay();
        util.click(selectCityFromDropdown);
        Thread.sleep(5000);

        util.click(selectedFlowDropdown);
        util.delay();
        util.click(selectedFlowFromDropdown);
        Thread.sleep(5000);

        util.click(districtNameDropdown);
        util.delay();
        util.click(selectDistrictFromDropdown);
        Thread.sleep(5000);

        util.click(zoneDropdown);
        util.delay();
        util.click(selectZoneFromDropdown);
        Thread.sleep(5000);
    }
}




