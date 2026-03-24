package Pageclass.HMapViewer;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BDistrictsBoundaryMap extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    //LOCATORS
    private final By DistrictsBoundaryMapWrapper = By.xpath("//span[normalize-space()='Districts Boundary Map']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//span[@aria-label='All']");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//span[@aria-label='All']");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//span[@aria-label='All']");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By districtDropdown = By.xpath("//span[@aria-label='All']");
    private final By selectDistrictFromDropdown = By.xpath("//span[normalize-space()='Ishbiliyah']");

    //CONSTRUCTOR
    public BDistrictsBoundaryMap(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createDistrictsBoundaryMap() throws InterruptedException {

        Thread.sleep(3000);
        util.click(DistrictsBoundaryMapWrapper);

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

        util.click(districtDropdown);
        util.delay();
        util.click(selectDistrictFromDropdown);
        Thread.sleep(3000);

    }
}
