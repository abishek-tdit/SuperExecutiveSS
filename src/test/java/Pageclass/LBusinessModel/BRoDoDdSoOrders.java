package Pageclass.LBusinessModel;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BRoDoDdSoOrders extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS
    private final By roDoDdSoOrdersWrapper = By.xpath("//span[normalize-space()='RO/DO/DD/SO Orders']");

    private final By allOrderTypesDropdown = By.xpath("//span[@aria-label='All Order Types']");
    private final By selectAllOrderTypesFromDropdown = By.xpath("//span[normalize-space()='Request Order']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By previousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    // CONSTRUCTOR
    public BRoDoDdSoOrders(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createRoDoDdSoOrders() throws InterruptedException {

        Thread.sleep(3000);
        util.click(roDoDdSoOrdersWrapper);

        util.click(allOrderTypesDropdown);
        util.delay();
        util.click(selectAllOrderTypesFromDropdown);

        util.click(startDateDropdown);
        util.click(previousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.delay();
        util.click(clickApply);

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

    }
}
