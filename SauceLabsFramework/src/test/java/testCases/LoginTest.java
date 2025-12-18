package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import testComponents.BaseTest;

/*
Verify the login functionality using standard_user and locked_out_user.
Username and password should be pulled from property file
*/

public class LoginTest extends BaseTest {

    @Test
    //verify Successful login with standard_user
    public void verifyValidLoginForStandardUser() throws Exception{

      //  WebDriver driver = new ChromeDriver();
        driver.get(readConfigUtils.getBaseURL());

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserName(readConfigUtils.getUsername1());
        loginPage.enterPassword(readConfigUtils.getPassword());
        loginPage.clickLoginBtn();
        ProductPage productPage = new ProductPage(driver);
        productPage.verifySuccessfulLoginNavigation();

        }

    //verify standard_user login with incorrect password
    @Test
    public void verifyInvalidLoginForStandardUser() throws Exception{

        //  WebDriver driver = new ChromeDriver();
        driver.get(readConfigUtils.getBaseURL());

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserName(readConfigUtils.getUsername1());
        loginPage.enterPassword("test");
        loginPage.clickLoginBtn();
        loginPage.verifyLoginUnsuccessfulErrorMessage();

    }

    //verify login failure for locked_out_user
    @Test
    public void verifyLoginForLockedOutUser() throws Exception{

        //  WebDriver driver = new ChromeDriver();
        driver.get(readConfigUtils.getBaseURL());

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserName(readConfigUtils.getUsername2());
        loginPage.enterPassword(readConfigUtils.getPassword());
        loginPage.clickLoginBtn();
        loginPage.verifyMsgForLockedUser();

    }

    //verify login with empty credentials
    @Test
    public void verifyEmptyCredential() throws Exception{

        //  WebDriver driver = new ChromeDriver();
        driver.get(readConfigUtils.getBaseURL());

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserName(readConfigUtils.getUsername2());
        loginPage.enterPassword("");
        loginPage.clickLoginBtn();
        loginPage.verifyMissingPasswordError();

    }





    }

