package Pageclass.GPOSStore;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class APOSStoreDetails extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS
    private final By POSStorePackage = By.xpath("//span[normalize-space()='POS Store']");
    private final By POSStoreDetailsWrapper = By.xpath("//span[normalize-space()='POS Store Details']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Egypt']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Assiut Governorate']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='Asyut']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[@class='ng-star-inserted'][normalize-space()='Asyut']");

    private final By storeNameDropdown = By.xpath("//label[normalize-space()='Store Name']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectStoreNameFromDropdown = By.xpath("//span[normalize-space()='NileMart Supermarket']");

    private final By enterContactPersonName = By.xpath("(//div[label[contains(text(),'Contact Person')]]//input)[1]");
    private final By enterMobileNumber = By.xpath("//div[3]//input[1]");

    private final By clickStartDateDropdown = By.xpath("//label[normalize-space()='Start Date']/following-sibling::p-calendar//input");
    private final By clickPreviousMonthFeb = By.xpath("//button[@aria-label='Previous Month']");
    private final By clickPreviousMonthJan = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By clickEndDateDropdown = By.xpath("//label[normalize-space()='End Date']/following-sibling::p-calendar//input");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By clickSearch = By.xpath("//span[normalize-space()='Search']");

    //DOC
    private final By clickBankDetailsView = By.xpath("//button[@title='View Bank details']//i[@class='pi pi-eye']");
    private final By closeBankDetailsView = By.xpath("//button[contains(@class,'p-dialog-header-close')]");

    private final By clickMachinesListView = By.xpath("//button[@title='View Machine details']//i[@class='pi pi-eye']");
    private final By POSMachineNameDropdown = By.xpath("//span[@aria-label='All']");
    private final By selectPOSMachineNameFromDropdown = By.xpath("//span[normalize-space()='TestingMachine']");
    private final By clickSearch1 = By.xpath("//span[normalize-space()='Search']");

    private final By goBackPOC = By.xpath("//i[@class='pi pi-arrow-left back-icons']");


    // CONSTRUCTOR
    public APOSStoreDetails(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createPOSStoreDetails() throws InterruptedException {

        Thread.sleep(3000);
        util.click(POSStorePackage);
        Thread.sleep(3000);
        util.click(POSStoreDetailsWrapper);

        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        util.click(cityDropdown);
        util.delay();
        util.click(selectCityFromDropdown);

        util.click(storeNameDropdown);
        util.delay();
        util.click(selectStoreNameFromDropdown);

        util.sendKeys(enterContactPersonName, "Ahmed Hassan");
        util.delay();
        util.sendKeys(enterMobileNumber, "01012345678");

        util.click(clickStartDateDropdown);
        util.click(clickPreviousMonthFeb);
        util.click(clickPreviousMonthJan);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(clickEndDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.delay();
        util.click(clickSearch);

        util.delay();
        util.click(clickBankDetailsView);
        util.delay();
        util.click(closeBankDetailsView);
        util.delay();
        util.click(clickMachinesListView);
//        util.delay();
//        util.click(POSMachineNameDropdown);
//        util.delay();
//        util.click(selectPOSMachineNameFromDropdown);
//        util.delay();
        util.click(clickSearch1);

        util.delay();
        util.click(goBackPOC);
    }
}


