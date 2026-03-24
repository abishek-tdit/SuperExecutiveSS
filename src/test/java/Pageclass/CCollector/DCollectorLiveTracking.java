package Pageclass.CCollector;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DCollectorLiveTracking extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS
    private final By collectorLiveTrackingWrapper = By.xpath("//span[normalize-space()='Collector Live Tracking']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By districtNameDropdown = By.xpath("//label[normalize-space()='District']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectDistrictFromDropdown = By.xpath("//span[normalize-space()='Ishbiliyah']");

    private final By collectorDropdown = By.xpath("//span[@aria-label='Collector']");
    private final By selectCollectorFromDropdown = By.xpath("//span[normalize-space()='Tilak Varma']");

    private final By dateDropdown = By.xpath("//input[@placeholder='Date']");
    private final By selectDateFromDropdown = By.xpath("//span[normalize-space()='15']");

    private final By routeDropdown = By.xpath("//p-dropdown[@placeholder='Route']");
    private final By selectRouteFromDropdown = By.xpath("//span[normalize-space()='Deviated']");

    private final By orderDropdown = By.xpath("//span[@aria-label='All']");
    private final By selectOrderFromDropdown = By.xpath("//span[normalize-space()='Today']");

    // CONSTRUCTOR
    public DCollectorLiveTracking(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD FOR COLLECTOR LIVE TRACKING
    public void createCollectorLiveTracking() throws InterruptedException {
        Thread.sleep(3000);
        util.click(collectorLiveTrackingWrapper);
        Thread.sleep(6000);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);
        Thread.sleep(3000);
        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);
        Thread.sleep(3000);
        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);
        Thread.sleep(3000);
        util.click(cityDropdown);
        util.delay();
        util.click(selectCityFromDropdown);
        Thread.sleep(3000);
        util.click(districtNameDropdown);
        util.delay();
        util.click(selectDistrictFromDropdown);
        Thread.sleep(3000);
        util.click(collectorDropdown);
        util.delay();
        util.click(selectCollectorFromDropdown);
        Thread.sleep(3000);
        util.click(dateDropdown);
        util.delay();
        util.click(selectDateFromDropdown);
        Thread.sleep(3000);
        util.click(routeDropdown);
        util.delay();
        util.click(selectRouteFromDropdown);
        Thread.sleep(3000);
        util.click(orderDropdown);
        util.delay();
        util.click(selectOrderFromDropdown);

    }
}

