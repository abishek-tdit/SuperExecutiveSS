package Testcase;

import Base.Baseclass;
import Pageclass.GPOSStore.APOSStoreDetails;
import Pageclass.GPOSStore.BPOSVoucherDetails;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class GPOSStoreTest extends Baseclass {

    @Test(priority = 22, description = "Verify creating a new POS Store Details works correctly")
    public void createPOSStoreDetailsTest() throws InterruptedException {
        APOSStoreDetails createPOSStoreDetails = new APOSStoreDetails((WebDriver) driver);
        createPOSStoreDetails.createPOSStoreDetails();
    }
    @Test(priority = 23, description = "Verify creating a new POS Voucher Details works correctly")
    public void createPOSVoucherDetailsTest() throws InterruptedException {
        BPOSVoucherDetails createPOSVoucherDetails = new BPOSVoucherDetails((WebDriver) driver);
        createPOSVoucherDetails.createPOSVoucherDetails();
    }

}
