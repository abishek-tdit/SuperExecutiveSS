package Pageclass.KUserReports;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DUsersSummary extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS

    private final By usersSummaryWrapper = By.xpath("//span[normalize-space()='Users Summary']");

    private final By startDateDropdown = By.xpath("//label[normalize-space()='Start Date:']/following-sibling::p-calendar//input");
    private final By previousMonth = By.xpath("//button[@aria-label='Previous Month']");
    private final By selectStartDateFromDropdown = By.xpath("//td[@aria-label='1']");

    private final By endDateDropdown = By.xpath("//label[normalize-space()='End Date:']/following-sibling::p-calendar//input");
    private final By selectEndDateFromDropdown = By.xpath("//td[@aria-label='23']");

    private final By clickApply = By.xpath("//button[normalize-space()='Apply Date']");

    // CONSTRUCTOR
    public DUsersSummary(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD
    public void createUsersSummary() throws InterruptedException {
        Thread.sleep(3000);
        util.click(usersSummaryWrapper);

        util.click(startDateDropdown);
        util.click(previousMonth);
        util.delay();
        util.click(selectStartDateFromDropdown);

        util.click(endDateDropdown);
        util.delay();
        util.click(selectEndDateFromDropdown);

        util.delay();
        util.click(clickApply);
    }
}