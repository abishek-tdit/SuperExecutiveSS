package Pageclass;

import Base.Baseclass;
import Utility.Utility;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends Baseclass {

    private final Utility util;

    public LoginPage(WebDriver driver) {
        this.util = new Utility(driver);
    }

    private final By USERNAME = By.xpath("//input[@placeholder='Username']");

    private final By PASSWORD = By.xpath("//input[@placeholder='Password']");

    private final By LOGIN_BTN = By.xpath("//button[normalize-space()='Sign In']");


    public void login(String user, String pass) {
        util.sendKeys(USERNAME, user);
        util.sendKeys(PASSWORD, pass);
        util.waitAndClick(LOGIN_BTN);
    }
}
