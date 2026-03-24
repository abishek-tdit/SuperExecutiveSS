package Pageclass.DCollectionCenter;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ACollectorToCollectionCenterStatus extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    //COLLECTOR TO COLLECTION CENTER STATUS LOCATORS
    private final By CollectionCenterPackage = By.xpath("//span[normalize-space()='Collection Center']");
    private final By collectorToCollectionCenterStatusWrapper = By.xpath("//span[normalize-space()='Collector To Collection Center Status']");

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

    private final By startDateDropdown = By.xpath("//label[contains(normalize-space(),'Start Date')]/following::input[@type='text'][1]");
    private final By previousMonthFeb = By.xpath("//button[@aria-label='Previous Month']");
    private final By previousMonthJan = By.xpath("//button[@aria-label='Previous Month']");
    private final By previousMonthDec = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//label[contains(normalize-space(),'End Date')]/following::input[@type='text'][1]");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By requestorTypeDropdown = By.xpath("//span[@aria-label='All']");
    private final By selectRequestorTypeFromDropdown = By.xpath("//span[normalize-space()='Domestic Requestor']");
    private final By clickSearch = By.xpath("//span[normalize-space()='Search']");

    private final By enterDoNo = By.xpath("//input[@placeholder='DO No']");
    private final By enterRoNo = By.xpath("//input[@placeholder='RO Number']");
    private final By enterCollectorName = By.xpath("//input[@placeholder='Collector Name']");

    private final By clickSearch1 = By.xpath("//span[normalize-space()='Search']");

    // CONSTRUCTOR
    public ACollectorToCollectionCenterStatus(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE COLLECTOR TO COLLECTION CENTER STATUS
    public void createCollectorToCollectionCenterStatus() throws InterruptedException {
        Thread.sleep(3000);
        util.click(CollectionCenterPackage);
        Thread.sleep(3000);
        util.click(collectorToCollectionCenterStatusWrapper);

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

        util.click(startDateDropdown);
        util.click(previousMonthFeb);
        util.click(previousMonthJan);
        util.click(previousMonthDec);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.click(requestorTypeDropdown);
        util.delay();
        util.click(selectRequestorTypeFromDropdown);

        util.delay();
        util.click(clickSearch);

        util.delay();
        util.sendKeys(enterDoNo, "AB-DO-9724");
        util.sendKeys(enterRoNo, "AB-RO-42334");
        util.sendKeys(enterCollectorName, "Khalid");

        util.delay();
        util.click(clickSearch1);
        util.delay();


    }
}



