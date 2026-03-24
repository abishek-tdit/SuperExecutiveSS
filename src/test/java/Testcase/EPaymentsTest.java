package Testcase;

import Base.Baseclass;
import Pageclass.EPayments.AProformaInvoiceStatus;
import Pageclass.EPayments.BVATInvoiceStatus;
import Pageclass.EPayments.CCashPaymentAgainstDDStatus;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class EPaymentsTest extends Baseclass {

    @Test(priority = 16, description = "Verify creating a new Proforma Invoice works correctly")
    public void createProformaInvoiceTest() throws InterruptedException {
        AProformaInvoiceStatus createProformaInvoiceStatus = new AProformaInvoiceStatus((WebDriver) driver);
        createProformaInvoiceStatus.createProformaInvoiceStatus();

    }
    @Test(priority = 17, description = "Verify creating a new VAT Invoice Status works correctly")
    public void createVATInvoiceStatusTest() throws InterruptedException {
        BVATInvoiceStatus createVATInvoiceStatus = new BVATInvoiceStatus((WebDriver) driver);
        createVATInvoiceStatus.createVATInvoiceStatus();

    }
    @Test(priority = 18, description = "Verify creating a new Cash Payment Against DD Status works correctly")
    public void createCashPaymentAgainstDDStatusTest() throws InterruptedException {
        CCashPaymentAgainstDDStatus createCashPaymentAgainstDDStatus = new CCashPaymentAgainstDDStatus((WebDriver) driver);
        createCashPaymentAgainstDDStatus.createCashPaymentAgainstDDStatus();

    }
}