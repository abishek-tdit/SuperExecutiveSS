package Pageclass.CCollector;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class APerformanceScoreCard extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    // LOCATORS
    private final By collectorPackage = By.xpath("//span[normalize-space()='Collector']");
    private final By performanceScoreCardWrapper = By.xpath("//span[normalize-space()='Performance Score Card']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By clickDate = By.xpath("//input[@placeholder='dd/mm/yy']");
    private final By selectEndDate = By.xpath("//span[normalize-space()='15']");

    private final By clickApply = By.xpath("//span[normalize-space()='Apply']");

    private final By viewCollectorId = By.xpath("//td[normalize-space()='803']");
    private final By closeReport = By.xpath("//div[contains(@class,'p-dialog')]//button[contains(@class,'p-dialog-header-close')]");
    // CONSTRUCTOR
    public APerformanceScoreCard(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //  METHOD FOR PERFORMANCE SCORECARD
    public void createPerformanceScoreCard() throws InterruptedException {
        Thread.sleep(3000);
        util.click(collectorPackage);
        Thread.sleep(3000);
        util.click(performanceScoreCardWrapper);

        util.delay();
        util.click(countryDropdown);
        util.delay();
        util.click(selectCountryFromDropdown);

        util.delay();
        util.click(regionDropdown);
        util.delay();
        util.click(selectRegionFromDropdown);

        util.delay();
        util.click(projectDropdown);
        util.delay();
        util.click(selectProjectFromDropdown);

        util.delay();
        util.click(cityDropdown);
        util.delay();
        util.click(selectCityFromDropdown);

        util.delay();
        util.click(clickDate);
        util.delay();
        util.click(selectEndDate);

        util.delay();
        util.click(clickApply);

        util.click(viewCollectorId);
        Thread.sleep(6000);
        util.click(closeReport);
    }
}

