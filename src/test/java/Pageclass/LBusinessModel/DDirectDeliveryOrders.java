package Pageclass.LBusinessModel;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DDirectDeliveryOrders extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS
    private final By directDeliveryOrdersWrapper = By.xpath("//span[normalize-space()='Direct Delivery Orders']");

    private final By allPaymentStatusDropdown = By.xpath("//span[@aria-label='All Payment Status']");
    private final By selectAllPaymentStatusFromDropdown = By.xpath("//span[normalize-space()='UnPaid']");

    private final By startDateDropdown = By.xpath("//input[@id='startDate']");
    private final By previousMonthFeb = By.xpath("//button[@aria-label='Previous Month']");
    private final By previousMonthJan = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//input[@id='endDate']");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Egypt']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionDropdown = By.xpath("//span[normalize-space()='Assiut Governorate']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='Asyut']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Abu Tig']");

    private final By clickViewRODetails = By.xpath("//tbody/tr[1]/td[1]/button[1]/span[1]");
    private final By clickViewCollectionCenterDetails = By.xpath("//span[@class='p-button-icon pi pi-eye']");
    private final By goBackCollectionCenterDetails = By.xpath("//i[@class='p-element pi pi-arrow-left text-white cursor-pointer']");
    private final By goBackRODetails = By.xpath("//i[@class='p-element pi pi-arrow-left text-white cursor-pointer']");

    // CONSTRUCTOR
    public DDirectDeliveryOrders(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createDirectDeliveryOrders() throws InterruptedException {

        Thread.sleep(3000);
        util.click(directDeliveryOrdersWrapper);

        util.click(allPaymentStatusDropdown);
        util.delay();
        util.click(selectAllPaymentStatusFromDropdown);

        util.click(startDateDropdown);
        util.click(previousMonthFeb);
        util.click(previousMonthJan);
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

        util.delay();
        util.click(clickViewRODetails);
//        util.delay();
//        util.click(clickViewCollectionCenterDetails);
//        util.delay();
//        util.click(goBackCollectionCenterDetails);

        util.delay();
        util.click(goBackRODetails);



    }
}
