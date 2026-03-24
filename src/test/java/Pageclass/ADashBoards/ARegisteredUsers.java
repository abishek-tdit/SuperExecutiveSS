package Pageclass.ADashBoards;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ARegisteredUsers extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // CITY LOCATORS
    private final By registeredUsersWrapper = By.xpath("//span[normalize-space()='Registered Users']");
    private final By clickCity = By.xpath("//h4[normalize-space()='Cities']");

    private final By countryDropdown0 = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown0 = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown0 = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown0 = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown0 = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown0 = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown0 = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown0 = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By clickDistricts0 = By.xpath("//i[@ptooltip='View District']");
    private final By goBackFromDistrict = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    private final By viewMap = By.xpath("//i[@ptooltip='View Map']");
    private final By goBackFromMap = By.xpath("//i[@class='p-element pi pi-arrow-left back-icon']");
    private final By goBackFromCity = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    // DISTRICT LOCATORS
    private final By clickDistricts1 = By.xpath("//h4[normalize-space()='Districts']");

    private final By countryDropdown1 = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown1 = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown1 = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionDropdown1 = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown1 = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown1 = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown1 = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown1 = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By districtDropdown1 = By.xpath("//label[normalize-space()='District']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectDistrictFromDropdown1 = By.xpath("//span[normalize-space()='Ishbiliyah']");

    private final By clickZones1 = By.xpath("//i[@ptooltip='View Zones']");
    private final By goBackFromZones1 = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    private final By viewMap1 = By.xpath("//i[@ptooltip='View Map']");
    private final By goBackFromMap1 = By.xpath("//i[@class='p-element pi pi-arrow-left back-icon']");
    private final By goBackFromDistricts = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    // ZONE LOCATORS
    private final By clickZones = By.xpath("//h4[normalize-space()='Zones']");

    private final By countryDropdown2 = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown2 = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown2 = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionDropdown2 = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown2 = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown2 = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown2 = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown2 = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By selectedFlowDropdown2 = By.xpath("//span[contains(@aria-label,'Select')]");
    private final By selectedFlowFromDropdown2 = By.xpath("//span[normalize-space()='By District']");

    private final By districtNameDropdown2 = By.xpath("//label[normalize-space()='District']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectDistrictFromDropdown2 = By.xpath("//span[normalize-space()='Ishbiliyah']");

    private final By zoneDropdown2 = By.xpath("//label[normalize-space()='Zone']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectZoneFromDropdown2 = By.xpath("//span[normalize-space()='Ishbilliyah Zone1']");

    private final By viewMap2 = By.xpath("//i[@ptooltip='View Map']");
    private final By goBackFromMap2 = By.xpath("//i[@class='p-element pi pi-arrow-left back-icon']");
    private final By goBackFromZone = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    //ZONE GROUP LOCATORS
    private final By clickZonesGroup = By.xpath("//h4[normalize-space()='Zones Group']");
    private final By goBackFromZonesGroup = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    //COLLECTOR LOCATORS
    private final By clickCollector = By.xpath("//h4[normalize-space()='Collectors']");

    private final By countryDropdown3 = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown3 = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown3 = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown3 = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown3 = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown3 = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown3 = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown3 = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By districtDropdown3 = By.xpath("//label[normalize-space()='District']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectDistrictFromDropdown3 = By.xpath("//span[normalize-space()='Ishbiliyah']");

    private final By enterCollectorName = By.xpath("//input[@placeholder='Search Collector Name']");
    private final By enterCollectorId = By.xpath("//input[@placeholder='Search Collector Id']");
    private final By goBackCollector = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    //REGISTERED USERS LOCATORS
    private final By clickRegisteredUsers = By.xpath("//h4[normalize-space()='Registered Users']");

    private final By countryDropdown4 = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown4 = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown4 = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown4 = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown4 = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown4 = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown4 = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown4 = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By clickAdvanceSearch = By.xpath("//chevronrighticon//*[local-name()='svg']");

    private final By requestorTypeDropdown = By.xpath("//span[@aria-label='All']");
    private final By selectRequestorTypeFromDropdown = By.xpath("//span[normalize-space()='Domestic']");

    private final By userCategoryDropdown = By.xpath("//span[@aria-label='Registered User']");
    private final By selectUserCategoryFromDropdown = By.xpath("//span[normalize-space()='Registered User']");

    private final By enterUserName = By.xpath("//input[@placeholder='Search User Name']");
    private final By enterUserId4 = By.xpath("//input[@placeholder='Search User Id']");

    private final By startDateDropdown = By.xpath("//p-calendar[@id='startDate']//input");
    private final By clickPreviousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//p-calendar[@id='endDate']//input");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='24']");

    private final By enterPhone4 = By.xpath("//input[@placeholder='Phone No']");

    private final By clickSearch4 = By.xpath("//span[normalize-space()='Search']");

    private final By goBackRegisteredUsers = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    //ON-BUSINESS USERS  LOCATORS
    private final By clickOnBusinessUsers = By.xpath("//h4[normalize-space()='On-Business Users']");

    private final By countryDropdown5 = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown5 = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown5 = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown5 = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown5 = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown5 = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown5 = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown5 = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By districtDropdown5 = By.xpath("//label[normalize-space()='District']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectDistrictFromDropdown5 = By.xpath("//span[normalize-space()='Ishbiliyah']");

    private final By zoneDropdown5 = By.xpath("//label[normalize-space()='Zone']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectZoneFromDropdown5 = By.xpath("//span[normalize-space()='Ishbilliyah Zone1']");

    private final By clickAdvanceSearch5 = By.xpath("//chevronrighticon//*[local-name()='svg']");

    private final By requestorTypeDropdown5 = By.xpath("//span[@aria-label='All']");
    private final By selectRequestorTypeFromDropdown5 = By.xpath("//span[normalize-space()='Domestic']");

    private final By userCategoryDropdown5 = By.xpath("//span[@aria-label='On-Business']");
    private final By selectUserCategoryFromDropdown5 = By.xpath("//span[normalize-space()='On-Business']");

    private final By enterUserName5 = By.xpath("//input[@placeholder='Search User Name']");
    private final By enterUserId5 = By.xpath("//input[@placeholder='Search User Id']");

    private final By startDateDropdown5 = By.xpath("//p-calendar[@id='startDate']//input");
    private final By clickPreviousMonthFeb = By.xpath("//button[@aria-label='Previous Month']");
    private final By clickPreviousMonthJan = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown5 = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown5 = By.xpath("//p-calendar[@id='endDate']//input");
    private final By selectEndDateFromDropdown5 = By.xpath("//td[@aria-label='24']");

    private final By enterPhone5 = By.xpath("//input[@placeholder='Phone No']");

    private final By clickSearch5 = By.xpath("//span[normalize-space()='Search']");

    private final By goBackOnBusinessUsers = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    //OFF-BUSINESS USERS  LOCATORS
    private final By clickOffBusinessUsers = By.xpath("//h4[normalize-space()='Off-Business Users']");

    private final By countryDropdown6 = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown6 = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown6 = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown6 = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown6 = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown6 = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown6 = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown6 = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By clickAdvanceSearch6 = By.xpath("//chevronrighticon//*[local-name()='svg']");

    private final By requestorTypeDropdown6 = By.xpath("//span[@aria-label='All']");
    private final By selectRequestorTypeFromDropdown6 = By.xpath("//span[normalize-space()='Domestic']");

    private final By userCategoryDropdown6 = By.xpath("//span[@aria-label='Off-Business']");
    private final By selectUserCategoryFromDropdown6 = By.xpath("//span[normalize-space()='Off-Business']");

    private final By enterUserName6 = By.xpath("//input[@placeholder='Search User Name']");
    private final By enterUserId6 = By.xpath("//input[@placeholder='Search User Id']");

    private final By startDateDropdown6 = By.xpath("//p-calendar[@id='startDate']//input");
    private final By clickPreviousMonthFeb6 = By.xpath("//button[@aria-label='Previous Month']");
    private final By clickPreviousMonthJan6 = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown6 = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown6 = By.xpath("//p-calendar[@id='endDate']//input");
    private final By selectEndDateFromDropdown6 = By.xpath("//td[@aria-label='24']");

    private final By enterPhone6 = By.xpath("//input[@placeholder='Phone No']");

    private final By clickSearch6 = By.xpath("//span[normalize-space()='Search']");

    private final By goBackOffBusinessUsers = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    //ACTIVE USERS LOCATORS
    private final By clickActiveUsers = By.xpath("//h4[normalize-space()='Active Users']");

    private final By countryDropdown7 = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown7 = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown7 = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown7 = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown7 = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown7 = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown7 = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown7 = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By clickAdvanceSearch7 = By.xpath("//chevronrighticon//*[local-name()='svg']");

    private final By requestorTypeDropdown7 = By.xpath("//span[@aria-label='All']");
    private final By selectRequestorTypeFromDropdown7 = By.xpath("//span[normalize-space()='Domestic']");

    private final By userCategoryDropdown7 = By.xpath("//span[@aria-label='Active Users']");
    private final By selectUserCategoryFromDropdown7 = By.xpath("//span[normalize-space()='Active Users']");

    private final By enterUserName7 = By.xpath("//input[@placeholder='Search User Name']");
    private final By enterUserId7 = By.xpath("//input[@placeholder='Search User Id']");

    private final By startDateDropdown7 = By.xpath("//p-calendar[@id='startDate']//input");
    private final By clickPreviousMonthFeb7 = By.xpath("//button[@aria-label='Previous Month']");
    private final By clickPreviousMonthJan7 = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown7 = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown7 = By.xpath("//p-calendar[@id='endDate']//input");
    private final By selectEndDateFromDropdown7 = By.xpath("//td[@aria-label='24']");

    private final By enterPhone7 = By.xpath("//input[@placeholder='Phone No']");

    private final By clickSearch7 = By.xpath("//span[normalize-space()='Search']");


    private final By goBackActiveUsers = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    //COLLECTION CENTER LOCATORS
    private final By clickCollectionCenter = By.xpath("//h4[normalize-space()='Collection Center']");

    private final By countryDropdown8 = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown8 = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown8 = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown8 = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown8 = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown8 = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown8 = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown8 = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By districtDropdown8 = By.xpath("//label[normalize-space()='District']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectDistrictFromDropdown8 = By.xpath("//span[normalize-space()='Ishbiliyah']");

    private final By enterCollectionCenterName = By.xpath("//input[@placeholder='Collection Center Name']");
    private final By enterSCollectionCenterId = By.xpath("//input[@placeholder='Collection Center Id']");

    private final By clickViewCCDetails = By.xpath("//i[contains(@class,'pi-eye')]");

    private final By goBack = By.xpath("//i[@class='p-element pi pi-angle-left back-icon']");
    private final By goBackToCollectionCenter = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    // ================== CONSTRUCTOR ==================

    // CONSTRUCTOR
    public ARegisteredUsers(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE REGISTERED USERS
    public void createRegisteredUsers() throws InterruptedException {
        Thread.sleep(3000);
        util.click(registeredUsersWrapper);

        //CITY
        util.delay();
        util.click(clickCity);
        Thread.sleep(3000);

        util.click(countryDropdown0);
        util.delay();
        util.click(selectCountryFromDropdown0);

        util.click(regionDropdown0);
        util.delay();
        util.click(selectRegionFromDropdown0);

        util.click(projectDropdown0);
        util.delay();
        util.click(selectProjectFromDropdown0);

        util.click(cityDropdown0);
        util.delay();
        util.click(selectCityFromDropdown0);

        util.delay();
        util.click(clickDistricts0);
        util.delay();
        util.click(goBackFromDistrict);

        util.delay();
        util.click(viewMap);
        Thread.sleep(5000);
        util.click(goBackFromMap);
        util.delay();
        util.click(goBackFromCity);

        //DISTRICT
        util.delay();
        util.click(clickDistricts1);
        Thread.sleep(3000);

        util.click(countryDropdown1);
        util.delay();
        util.click(selectCountryFromDropdown1);

        util.click(regionDropdown1);
        util.delay();
        util.click(selectRegionDropdown1);

        util.click(projectDropdown1);
        util.delay();
        util.click(selectProjectFromDropdown1);

        util.click(cityDropdown1);
        util.delay();
        util.click(selectCityFromDropdown1);

        util.click(districtDropdown1);
        util.delay();
        util.click(selectDistrictFromDropdown1);

        util.delay();
        util.click(clickZones1);
        util.delay();
        util.click(goBackFromZones1);

        util.delay();
        util.click(viewMap1);
        Thread.sleep(5000);
        util.click(goBackFromMap1);
        util.delay();
        util.click(goBackFromDistricts);

        //ZONE
        util.delay();
        util.click(clickZones);
        Thread.sleep(6000);

        util.click(countryDropdown2);
        util.delay();
        util.click(selectCountryFromDropdown2);
        Thread.sleep(3000);

        util.click(regionDropdown2);
        util.delay();
        util.click(selectRegionDropdown2);
        Thread.sleep(3000);

        util.click(projectDropdown2);
        util.delay();
        util.click(selectProjectFromDropdown2);
        Thread.sleep(3000);

        util.click(cityDropdown2);
        util.delay();
        util.click(selectCityFromDropdown2);
        Thread.sleep(3000);

        util.click(selectedFlowDropdown2);
        util.delay();
        util.click(selectedFlowFromDropdown2);
        Thread.sleep(3000);

        util.click(districtNameDropdown2);
        util.delay();
        util.click(selectDistrictFromDropdown2);
        Thread.sleep(3000);

        util.click(zoneDropdown2);
        util.delay();
        util.click(selectZoneFromDropdown2);
        Thread.sleep(6000);
        util.click(viewMap2);
        Thread.sleep(5000);
        util.click(goBackFromMap2);
        util.delay();
        util.click(goBackFromZone);

        //ZONE-GROUP
        util.delay();
        util.click(clickZonesGroup);
        util.delay();
        util.click(goBackFromZonesGroup);

        //COLLECTOR
        util.delay();
        util.click(clickCollector);

        util.click(countryDropdown3);
        util.delay();
        util.click(selectCountryFromDropdown3);

        util.click(regionDropdown3);
        util.delay();
        util.click(selectRegionFromDropdown3);

        util.click(projectDropdown3);
        util.delay();
        util.click(selectProjectFromDropdown3);

        util.click(cityDropdown3);
        util.delay();
        util.click(selectCityFromDropdown3);

        util.click(districtDropdown3);
        util.delay();
        util.click(selectDistrictFromDropdown3);

        util.delay();
        util.sendKeys(enterCollectorName, "ShivamDube");
        util.sendKeys(enterCollectorId, "58810");
        Thread.sleep(5000);
        util.click(goBackCollector);

        //REGISTERED USERS
        util.delay();
        util.click(clickRegisteredUsers);
        Thread.sleep(5000);

        util.click(countryDropdown4);
        util.delay();
        util.click(selectCountryFromDropdown4);
        Thread.sleep(3000);

        util.click(regionDropdown4);
        util.delay();
        util.click(selectRegionFromDropdown4);
        Thread.sleep(3000);

        util.click(projectDropdown4);
        util.delay();
        util.click(selectProjectFromDropdown4);
        Thread.sleep(3000);

        util.click(cityDropdown4);
        util.delay();
        util.click(selectCityFromDropdown4);
        Thread.sleep(3000);

        util.delay();
        util.click(clickAdvanceSearch);

        util.click(requestorTypeDropdown);
        util.delay();
        util.click(selectRequestorTypeFromDropdown);

        util.click(userCategoryDropdown);
        util.delay();
        util.click(selectUserCategoryFromDropdown);

        util.delay();
        util.sendKeys(enterUserName, "manoj sss");
        util.delay();
        util.sendKeys(enterUserId4, "58818");

        util.click(startDateDropdown);
        util.click(clickPreviousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.delay();
        util.sendKeys(enterPhone4, "0500000847");

        util.delay();
        util.click(clickSearch4);
        Thread.sleep(6000);
        util.delay();
        util.click(goBackRegisteredUsers);

        //ON-BUSINESS USERS
        util.delay();
        util.click(clickOnBusinessUsers);

        util.click(countryDropdown5);
        util.delay();
        util.click(selectCountryFromDropdown5);
        Thread.sleep(3000);

        util.click(regionDropdown5);
        util.delay();
        util.click(selectRegionFromDropdown5);
        Thread.sleep(3000);

        util.click(projectDropdown5);
        util.delay();
        util.click(selectProjectFromDropdown5);
        Thread.sleep(3000);

        util.click(cityDropdown5);
        util.delay();
        util.click(selectCityFromDropdown5);

        util.click(districtDropdown5);
        util.delay();
        util.click(selectDistrictFromDropdown5);

        util.click(zoneDropdown5);
        util.delay();
        util.click(selectZoneFromDropdown5);

        util.delay();
        util.click(clickAdvanceSearch5);
        util.delay();
        util.click(requestorTypeDropdown5);
        util.delay();
        util.click(selectRequestorTypeFromDropdown5);
        util.delay();
        util.click(userCategoryDropdown5);
        util.delay();
        util.click(selectUserCategoryFromDropdown5);
        util.delay();
        util.setValueUsingJS(enterUserName5, "فيصل الشمري");
        util.delay();
        util.sendKeys(enterUserId5, "55478");

        util.delay();
        util.click(startDateDropdown5);
        util.click(clickPreviousMonthFeb);
        util.click(clickPreviousMonthJan);
        util.delay();
        util.click(selectStartDateFromDropdown5);

        util.click(endDateDropdown5);
        util.delay();
        util.click(selectEndDateFromDropdown5);

        util.delay();
        util.sendKeys(enterPhone5, "0555897616");

        util.delay();
        util.click(clickSearch5);
        Thread.sleep(6000);
        util.click(goBackOnBusinessUsers);

        //OFF-BUSINESS USERS
        util.delay();
        util.click(clickOffBusinessUsers);
        Thread.sleep(3000);

        util.click(countryDropdown6);
        util.delay();
        util.click(selectCountryFromDropdown6);
        Thread.sleep(3000);

        util.click(regionDropdown6);
        util.delay();
        util.click(selectRegionFromDropdown6);
        Thread.sleep(3000);

        util.click(projectDropdown6);
        util.delay();
        util.click(selectProjectFromDropdown6);
        Thread.sleep(3000);

        util.click(cityDropdown6);
        util.delay();
        util.click(selectCityFromDropdown6);
        Thread.sleep(3000);

        util.delay();
        util.click(clickAdvanceSearch6);
        util.delay();
        util.click(requestorTypeDropdown6);
        util.delay();
        util.click(selectRequestorTypeFromDropdown6);
        util.delay();
        util.click(userCategoryDropdown6);
        util.delay();
        util.click(selectUserCategoryFromDropdown6);

        util.delay();
        util.setValueUsingJS(enterUserName6, "حياه المالكي");
        util.delay();
        util.sendKeys(enterUserId6, "58764");

        util.click(startDateDropdown6);
        util.click(clickPreviousMonthFeb6);
        util.click(clickPreviousMonthJan6);
        util.delay();
        util.click(selectStartDateFromDropdown6);

        util.click(endDateDropdown6);
        util.delay();
        util.click(selectEndDateFromDropdown6);

        util.delay();
        util.sendKeys(enterPhone6, "0504293214");

        util.delay();
        util.click(clickSearch6);

        Thread.sleep(5000);
        util.delay();
        util.click(goBackOffBusinessUsers);

        //ACTIVE-USERS
        util.delay();
        util.click(clickActiveUsers);
        Thread.sleep(3000);

        util.click(countryDropdown7);
        util.delay();
        util.click(selectCountryFromDropdown7);
        Thread.sleep(3000);

        util.click(regionDropdown7);
        util.delay();
        util.click(selectRegionFromDropdown7);
        Thread.sleep(3000);

        util.click(projectDropdown7);
        util.delay();
        util.click(selectProjectFromDropdown7);
        Thread.sleep(3000);

        util.click(cityDropdown7);
        util.delay();
        util.click(selectCityFromDropdown7);
        Thread.sleep(3000);

        util.delay();
        util.click(clickAdvanceSearch7);
        util.delay();
        util.click(requestorTypeDropdown7);
        util.delay();
        util.click(selectRequestorTypeFromDropdown7);
        util.delay();
        util.click(userCategoryDropdown7);
        util.delay();
        util.click(selectUserCategoryFromDropdown7);

        util.delay();
        util.setValueUsingJS(enterUserName7, "منيره الهاجري");
        util.delay();
        util.sendKeys(enterUserId7, "58589");

        util.click(startDateDropdown7);
        util.click(clickPreviousMonthFeb7);
        util.click(clickPreviousMonthJan7);
        util.delay();
        util.click(selectStartDateFromDropdown7);

        util.click(endDateDropdown7);
        util.delay();
        util.click(selectEndDateFromDropdown7);

        util.delay();
        util.sendKeys(enterPhone7, "0500612229");

        util.delay();
        util.click(clickSearch7);

        Thread.sleep(5000);
        util.click(goBackActiveUsers);

        //COLLECTION-CENTER
        util.delay();
        util.click(clickCollectionCenter);
        Thread.sleep(3000);

        util.click(countryDropdown8);
        util.delay();
        util.click(selectCountryFromDropdown8);
        Thread.sleep(3000);

        util.click(regionDropdown8);
        util.delay();
        util.click(selectRegionFromDropdown8);
        Thread.sleep(3000);

        util.click(projectDropdown8);
        util.delay();
        util.click(selectProjectFromDropdown8);
        Thread.sleep(3000);

        util.click(cityDropdown8);
        util.delay();
        util.click(selectCityFromDropdown8);
        Thread.sleep(3000);

        util.click(districtDropdown8);
        util.delay();
        util.click(selectDistrictFromDropdown8);
        Thread.sleep(3000);
        util.setValueUsingJS(enterCollectionCenterName, "TDIT Company");
        util.sendKeys(enterSCollectionCenterId, "58771");

        Thread.sleep(4000);
        util.click(clickViewCCDetails);
        Thread.sleep(6000);
        util.click(goBack);
        util.delay();
        util.click(goBackToCollectionCenter);
    }
}