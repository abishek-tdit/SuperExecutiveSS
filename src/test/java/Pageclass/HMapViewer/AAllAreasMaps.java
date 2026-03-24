package Pageclass.HMapViewer;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AAllAreasMaps extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    //LOCATORS
    private final By mapViewerPackage = By.xpath("//span[normalize-space()='Map Viewer']");
    private final By allAreasMapsWrapper = By.xpath("//span[normalize-space()='All Areas Maps']");

    private final By countryDropdown = By.xpath("//span[@aria-label='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//span[@aria-label='Select Region']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By cityDropdown = By.xpath("//span[@id='cityId']");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By districtDropdown = By.xpath("//span[@id='districtId']");
    private final By selectDistrictFromDropdown = By.xpath("//span[normalize-space()='Ishbiliyah']");

    private final By zoneDropdown = By.xpath("//span[@id='zoneId']");
    private final By selectZoneFromDropdown = By.xpath("//span[normalize-space()='Ishbilliyah Zone1']");

    //CONSTRUCTOR
    public AAllAreasMaps(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //METHOD
    public void createAllAreasMaps() throws InterruptedException {

        Thread.sleep(3000);
        util.click(mapViewerPackage);
        Thread.sleep(5000);
        util.click(allAreasMapsWrapper);
        Thread.sleep(10000);
        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);
        Thread.sleep(4000);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);
        Thread.sleep(4000);

        util.click(cityDropdown);
        util.delay();
        util.click(selectCityFromDropdown);
        Thread.sleep(4000);

        util.click(districtDropdown);
        util.delay();
        util.click(selectDistrictFromDropdown);
        Thread.sleep(4000);

        util.click(zoneDropdown);
        util.delay();
        util.click(selectZoneFromDropdown);
        Thread.sleep(4000);

    }
}
