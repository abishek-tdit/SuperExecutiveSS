package Pageclass.KUserReports;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CIdleRequestors extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS

    private final By idleRequestorsWrapper = By.xpath("//span[normalize-space()='Idle Requestors']");

    private final By enterIdleDays = By.xpath("//input[@placeholder='Min Days']");

    private final By startDateDropdown = By.xpath("//input[@placeholder='dd/mm/yy']");
    private final By previousMonthFeb = By.xpath("//button[@aria-label='Previous Month']");
    private final By previousMonthJan = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//input[@placeholder='dd/mm/yyyy']");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By enterPhone = By.xpath("//input[@placeholder='Search Phone']");

    // CONSTRUCTOR
    public CIdleRequestors(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createIdleRequestors() throws InterruptedException {
        Thread.sleep(3000);
        util.click(idleRequestorsWrapper);

        util.sendKeys(enterIdleDays, "30");

        util.click(startDateDropdown);
        util.click(previousMonthFeb);
        util.click(previousMonthJan);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);
        util.delay();
        util.sendKeys(enterPhone, "0542232603");
    }
}