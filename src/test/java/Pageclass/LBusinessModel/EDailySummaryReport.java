package Pageclass.LBusinessModel;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class EDailySummaryReport extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS
    private final By dailySummaryReportWrapper = By.xpath("//span[normalize-space()='Daily Summary Report']");

    private final By countryDropdown = By.xpath("//span[@aria-label='Select Country']");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//span[@aria-label='Select Region']");
    private final By selectRegionDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//span[@aria-label='Select Project']");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//span[@aria-label='Select City']");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By categoryDropdown = By.xpath("//span[@aria-label='All']");
    private final By selectCategoryFromDropdown = By.xpath("//span[normalize-space()='Today']");

    // CONSTRUCTOR
    public EDailySummaryReport(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createDailySummaryReport() throws InterruptedException {

        Thread.sleep(3000);
        util.click(dailySummaryReportWrapper);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionDropdown);

        util.click(projectDropdown);
        util.delay();
//        util.click(selectProjectFromDropdown);

        util.click(cityDropdown);
        util.delay();
//        util.click(selectCityFromDropdown);

        util.click(categoryDropdown);
        util.delay();
        util.click(selectCategoryFromDropdown);
    }
}


