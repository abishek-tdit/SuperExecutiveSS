package Pageclass.EPayments;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BVATInvoiceStatus extends Baseclass  {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS
    private final By VATInvoiceStatusWrapper = By.xpath("//span[normalize-space()='VAT-Invoice Status']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='Bqaiq Project']");

    private final By startDateDropdown = By.xpath("//input[@placeholder='Start Date']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//input[@placeholder='End Date']");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By enterTaxInvoiceNo = By.xpath("//input[@id='username']");
    private final By clickSearch = By.xpath("//button[normalize-space()='Search']");

    private final By clickActionViewPDF1 = By.xpath("//button[normalize-space()='View PDF']");
    private final By cancelViewPDF1 = By.xpath("//button[contains(@class,'p-dialog-header-close')]");

    private final By clickPaidStatus  = By.xpath("//button[normalize-space()='Paid Status']");

    private final By viewIRDetails = By.xpath("//button[normalize-space()='IR details']");
    private final By viewSummary = By.xpath("//button[normalize-space()='View Summary']");

    private final By clickMaterials = By.xpath("//span[@class='p-button-label']");
    private final By close = By.xpath("//button[contains(@class,'p-dialog-header-close')]");

    private final By goBackIRRO = By.xpath("//i[@class='pi pi-arrow-left']");
    private final By goBackIR = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    // CONSTRUCTOR
    public BVATInvoiceStatus(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createVATInvoiceStatus() throws InterruptedException {

        Thread.sleep(3000);
        util.click(VATInvoiceStatusWrapper);
        Thread.sleep(3000);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionDropdown);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        util.click(startDateDropdown);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.delay();
        util.sendKeys(enterTaxInvoiceNo, "1552500000045");

        util.delay();
        util.click(clickSearch);
        Thread.sleep(4000);

//        util.click(clickActionViewPDF1);
//        Thread.sleep(5000);
//        util.click(cancelViewPDF1);
//
//        util.delay();
//        util.click(clickPaidStatus);
//        Thread.sleep(3000);
//
//
//        util.delay();
//        util.click(viewIRDetails);
//        util.delay();
//        util.click(viewSummary);
//
//
//        util.delay();
//        util.click(clickMaterials);
//        util.delay();
//        util.click(close);
//
//        util.delay();
//        util.click(goBackIRRO);
//        util.delay();
//        util.click(goBackIR);
    }
}