package Pageclass.CCollector;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BCollectorCalendar extends Baseclass {
    private final WebDriver driver;
    private final Utility util;

    //LOCATORS
    private final By CollectorCalendarWrapper = By.xpath("//span[normalize-space()='Collector Calendar']");

    private final By countryDropdown = By.xpath("//label[normalize-space()='Country']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCountryFromDropdown = By.xpath("//span[normalize-space()='Saudi Arabia']");

    private final By regionDropdown = By.xpath("//label[normalize-space()='Region']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectRegionFromDropdown = By.xpath("//span[normalize-space()='Eastern Region']");

    private final By projectDropdown = By.xpath("//label[normalize-space()='Project']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectProjectFromDropdown = By.xpath("//span[normalize-space()='AL Mashreq-Bqaiq']");

    private final By cityDropdown = By.xpath("//label[normalize-space()='City']/following::div[contains(@class,'p-dropdown')][1]");
    private final By selectCityFromDropdown = By.xpath("//span[normalize-space()='Bqaiq']");

    private final By clickDay = By.xpath("(//div[contains(@class,'cell')])[1]");
    private final By goBackCollectorSchedule= By.xpath("//i[@class='pi pi-arrow-left back-icons']");

    //CONSTRUCTOR
    public BCollectorCalendar(WebDriver driver) {
        this.driver = driver;
        this.util = new Utility(driver);
    }

    //METHOD FOR COLLECTOR CALENDAR
    public void createCollectorCalendar() throws InterruptedException {

        Thread.sleep(3000);
        util.click(CollectorCalendarWrapper);
        Thread.sleep(3000);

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

        util.click(clickDay);
        util.delay();
        util.click(goBackCollectorSchedule);

    }

}