package testCases;

import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;
import testComponents.BaseTest;

/*
Verify all the 4 sorting options in product listing page
*/

public class ProductSortTest extends BaseTest {


    @Test
    //verify ascending name sort
    public  void verifyNameAscSort() throws Exception{
        driver.get(readConfigUtils.getBaseURL());

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserName(readConfigUtils.getUsername1());
        loginPage.enterPassword(readConfigUtils.getPassword());
        loginPage.clickLoginBtn();

        ProductPage productPage = new ProductPage(driver);
        productPage.verifySuccessfulLoginNavigation();
        productPage.verifyNameAscSortedList();

    }

    //verify descending name sort
    @Test
    public void verifyNameDesSort() throws Exception{
        driver.get(readConfigUtils.getBaseURL());

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserName(readConfigUtils.getUsername1());
        loginPage.enterPassword(readConfigUtils.getPassword());
        loginPage.clickLoginBtn();

        ProductPage productPage = new ProductPage(driver);
        productPage.verifySuccessfulLoginNavigation();
        productPage.verifyNameDesSortedList();

    }

    //verify price low ro high sort
    @Test
    public void verifyPriceLowToHighSort() throws Exception{
        driver.get(readConfigUtils.getBaseURL());

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserName(readConfigUtils.getUsername1());
        loginPage.enterPassword(readConfigUtils.getPassword());
        loginPage.clickLoginBtn();

        ProductPage productPage = new ProductPage(driver);
        productPage.verifySuccessfulLoginNavigation();
        productPage.verifyPriceLowToHighSortedList();


    }

    //verify price high to low sort
    @Test
    public void verifyPriceHighToLowSort() throws Exception{
        driver.get(readConfigUtils.getBaseURL());

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserName(readConfigUtils.getUsername1());
        loginPage.enterPassword(readConfigUtils.getPassword());
        loginPage.clickLoginBtn();

        ProductPage productPage = new ProductPage(driver);
        productPage.verifySuccessfulLoginNavigation();
        productPage.verifyPriceHighToLowSortedList();


    }

}
