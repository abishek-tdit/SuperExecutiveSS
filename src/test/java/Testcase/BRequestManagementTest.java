package Testcase;

import Base.Baseclass;
import Pageclass.BRequestManagement.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class BRequestManagementTest extends Baseclass {

    @Test(priority = 7, description = "Verify creating a new Request Summary works correctly")
    public void createRequestSummaryTest() throws InterruptedException {
        ARequestSummary createRequestSummary = new ARequestSummary((WebDriver) driver);
        createRequestSummary.createRequestSummary();
    }
}
