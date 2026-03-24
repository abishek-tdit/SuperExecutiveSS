package Pageclass.ADashBoards;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BMobileUsers extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // TOTAL REGISTER USERS LOCATORS
    private final By mobileUsersWrapper = By.xpath("//button[normalize-space()='Mobile Users']");
    private final By clickTotalRegisterUsers = By.xpath("//span[normalize-space()='Total Register Users']");

    private final By countryDropdown1 = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown1 = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown1 = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown1 = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown1 = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown1 = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown1 = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown1 = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By enterUserId1 = By.xpath("//input[@placeholder='User Id']");
    private final By enterUserName1 = By.xpath("//input[@placeholder='User Name']");
    private final By enterPhoneNo1 = By.xpath("//input[@placeholder='Phone']");

    private final By clickSearch1 = By.xpath("//span[normalize-space()='Search']");
    private final By goBackAllMobileUsers = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    // ANDROID REGISTER USERS LOCATORS
    private final By clickAndroidRegisterUsers = By.xpath("//span[contains(text(),'Android Register')]");

    private final By countryDropdown2 = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown2 = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown2 = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown2 = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown2 = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown2 = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown2 = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown2 = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By enterUserId2 = By.xpath("//input[@placeholder='User Id']");
    private final By enterUserName2 = By.xpath("//input[@placeholder='User Name']");
    private final By enterPhoneNo2 = By.xpath("//input[@placeholder='Phone']");

    private final By clickSearch2 = By.xpath("//span[normalize-space()='Search']");
    private final By goBackAndroidUsers = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    // IOS REGISTER USERSs LOCATORS
    private final By clickIOSRegisterUsers = By.xpath("//span[contains(text(),'iOS Register')]");

    private final By countryDropdown3 = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown3 = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown3 = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown3 = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown3 = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown3 = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown3 = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown3 = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By enterUserId3 = By.xpath("//input[@placeholder='User Id']");
    private final By enterUserName3 = By.xpath("//input[@placeholder='User Name']");
    private final By enterPhoneNo3 = By.xpath("//input[@placeholder='Phone']");

    private final By clickSearch3 = By.xpath("//span[normalize-space()='Search']");
    private final By goBackIOSUsers = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    // OTHERS REGISTER USERS LOCATORS
    private final By clickOtherRegisterUsers = By.xpath("//span[contains(text(),'Other Register')]");

    private final By countryDropdown4 = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown4 = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown4 = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown4 = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown4 = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown4 = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown4 = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown4 = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By enterUserId4 = By.xpath("//input[@placeholder='User Id']");
    private final By enterUserName4 = By.xpath("//input[@placeholder='User Name']");
    private final By enterPhoneNo4 = By.xpath("//input[@placeholder='Phone']");


    private final By clickSearch4 = By.xpath("//span[normalize-space()='Search']");
    private final By goBackOtherUsers = By.xpath("//i[@class='p-element pi pi-arrow-left back-icons']");

    // CONSTRUCTOR
    public BMobileUsers(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD TO CREATE MOBILE USERS
    public void createMobileUsers() throws InterruptedException {
//      Total Register Users
        Thread.sleep(3000);
        util.click(mobileUsersWrapper);
        Thread.sleep(3000);
        util.click(clickTotalRegisterUsers);
        Thread.sleep(10000);

        util.click(countryDropdown1);
        util.delay();
        util.click(selectCountryFromDropdown1);
        Thread.sleep(3000);

        util.click(regionDropdown1);
        util.delay();
        util.click(selectRegionFromDropdown1);
        Thread.sleep(3000);

        util.click(projectDropdown1);
        util.delay();
        util.click(selectProjectFromDropdown1);
        Thread.sleep(3000);

        util.click(cityDropdown1);
        util.delay();
        util.click(selectCityFromDropdown1);
        Thread.sleep(3000);

        util.delay();
        util.sendKeys(enterUserId1, "58771");
        util.sendKeys(enterUserName1, "TDIT Company");
        util.sendKeys(enterPhoneNo1, "0500087452");

        util.delay();
        util.click(clickSearch1);
        Thread.sleep(6000);
        util.click(goBackAllMobileUsers);

//      ANDROID REGISTER USERS
        Thread.sleep(3000);
        util.click(clickAndroidRegisterUsers);
        Thread.sleep(10000);

        util.click(countryDropdown2);
        util.delay();
        util.click(selectCountryFromDropdown2);
        Thread.sleep(3000);

        util.click(regionDropdown2);
        util.delay();
        util.click(selectRegionFromDropdown2);
        Thread.sleep(3000);

        util.click(projectDropdown2);
        util.delay();
        util.click(selectProjectFromDropdown2);
        Thread.sleep(3000);

        util.click(cityDropdown2);
        util.delay();
        util.click(selectCityFromDropdown2);
        Thread.sleep(3000);

        util.delay();
        util.sendKeys(enterUserId2, "58769");
        util.sendKeys(enterUserName2, "Sanju Samson");
        util.sendKeys(enterPhoneNo2, "0535789516");

        util.delay();
        util.click(clickSearch2);
        Thread.sleep(6000);
        util.click(goBackAndroidUsers);

//      IOS REGISTER USERS
        Thread.sleep(3000);
        util.click(clickIOSRegisterUsers);
        Thread.sleep(10000);

        util.click(countryDropdown3);
        util.delay();
        util.click(selectCountryFromDropdown3);
        Thread.sleep(3000);

        util.click(regionDropdown3);
        util.delay();
        util.click(selectRegionFromDropdown3);
        Thread.sleep(3000);

        util.click(projectDropdown3);
        util.delay();
        util.click(selectProjectFromDropdown3);
        Thread.sleep(3000);

        util.click(cityDropdown3);
        util.delay();
        util.click(selectCityFromDropdown3);
        Thread.sleep(3000);

        util.delay();
        util.sendKeys(enterUserId3, "58600");
        util.sendKeys(enterUserName3, "Esraa");
        util.sendKeys(enterPhoneNo3, "0550566542");

        util.delay();
        util.click(clickSearch3);
        Thread.sleep(6000);
        util.click(goBackIOSUsers);

//      OTHERS REGISTER USERS
        Thread.sleep(3000);
        util.click(clickOtherRegisterUsers);
        Thread.sleep(10000);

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
        util.sendKeys(enterUserId4, "1665");
        util.sendKeys(enterUserName4, "shehdad");
        util.sendKeys(enterPhoneNo4, "0530820617");

        util.delay();
        util.click(clickSearch4);
        Thread.sleep(6000);
        util.click(goBackOtherUsers);
    }

}