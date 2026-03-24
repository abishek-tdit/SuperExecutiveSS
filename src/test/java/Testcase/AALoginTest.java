package Testcase;
import Base.Baseclass;
import Pageclass.*;
import org.testng.annotations.Test;


public class AALoginTest extends Baseclass {

    private static final String USERNAME = "SuperExecutive";
    private static final String PASSWORD = "SuperExecutive@123";

    @Test(priority = 1)
    public void loginTest() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("SuperExecutive", "SuperExecutive@123");
    }
}