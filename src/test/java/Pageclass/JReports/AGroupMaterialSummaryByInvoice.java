package Pageclass.JReports;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AGroupMaterialSummaryByInvoice extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS

    private final By reportsPackage = By.xpath("//span[normalize-space()='Reports']");
    private final By orderSummaryReports = By.xpath("//span[normalize-space()='Order Summary Reports']");
    private final By GroupMaterialSummaryByInvoiceWrapper = By.xpath("//span[normalize-space()='Group Material Summary By Invoice']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By districtDropdown = By.xpath("//label[normalize-space()='District']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectDistrictFromDropdown = By.xpath("//span[normalize-space()='Ishbiliyah']");


    // CONSTRUCTOR
    public AGroupMaterialSummaryByInvoice(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE Group Material Summary By Invoice
    public void createGroupMaterialSummaryByInvoice() throws InterruptedException {
        Thread.sleep(3000);
        util.click(reportsPackage);
        Thread.sleep(5000);
        util.click(orderSummaryReports);
        Thread.sleep(5000);
        util.click(GroupMaterialSummaryByInvoiceWrapper);

        util.delay();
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

        util.click(districtDropdown);
        util.delay();
        util.click(selectDistrictFromDropdown);
        Thread.sleep(3000);
    }
}


















