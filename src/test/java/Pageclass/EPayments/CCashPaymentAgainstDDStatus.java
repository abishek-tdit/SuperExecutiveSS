package Pageclass.EPayments;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CCashPaymentAgainstDDStatus extends Baseclass {

    private final WebDriver driver;
    private final Utility util;

    // ================== LOCATORS ==================

    private final By clickCashPaymentAgainstDDStatusWrapper = By.xpath("//span[normalize-space()='Cash Payment against DD Status']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By startDateDropdown = By.xpath("//input[@placeholder='Start Date']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//input[@placeholder='End Date']");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By enterOrderID = By.xpath("(//div[@class='vat--invoice-container']//input)[1]");
    private final By enterTransactionID = By.xpath("(//div[@class='vat--invoice-container']//input)[2]");

    private final By clickSearch = By.xpath("//button[normalize-space()='Search']");

    private final By clickPaidStatus = By.xpath("//button[normalize-space()='Paid Status']");

    // ================== CONSTRUCTOR ==================

    public CCashPaymentAgainstDDStatus(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    // ================== METHOD ==================

    public void createCashPaymentAgainstDDStatus() throws InterruptedException {
        Thread.sleep(3000);
        util.click(clickCashPaymentAgainstDDStatusWrapper);

        // -------- COUNTRY --------
        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        // -------- REGION --------
        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionDropdown);

        // -------- PROJECT --------
        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        // -------- START DATE --------
        util.click(startDateDropdown);
        util.delay();
        util.click(selectStartDateFromDropdown);

        // -------- END DATE --------
        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        // -------- INPUT FIELDS --------
        util.delay();
        util.sendKeys(enterOrderID, "AB-RO-49834");
        util.sendKeys(enterTransactionID, "72872");

        // -------- SEARCH --------
        util.click(clickSearch);
        util.delay();

        // -------- PAID STATUS --------
        util.delay();
        util.click(clickPaidStatus);
        util.delay();
    }
}
