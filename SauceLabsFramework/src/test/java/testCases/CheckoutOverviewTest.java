package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;
import testComponents.BaseTest;

import java.util.HashSet;
import java.util.List;
import java.util.Set;


//Verify Product Details Display in Checkout Overview Page
public class CheckoutOverviewTest extends BaseTest {



    //verifies name , price, desc
    @Test
    public void verifyDetailsDisplay() throws Exception{

        driver.get(readConfigUtils.getBaseURL());

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserName(readConfigUtils.getUsername1());
        loginPage.enterPassword(readConfigUtils.getPassword());
        loginPage.clickLoginBtn();

        ProductPage productPage = new ProductPage(driver);
        productPage.verifySuccessfulLoginNavigation();
        productPage.addMultipleProductsToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.goToCart();
        cartPage.goToCheckoutPage();
        cartPage.enterFirstName(readConfigUtils.getFirstName());
        cartPage.enterLastName(readConfigUtils.getLastName());
        cartPage.enterZipCode(readConfigUtils.getZipCode());
        cartPage.clickContinueBtn();
        cartPage.verifyInputRedirection();

        //verify the list of items added in the cart - item names, desc and price
        Assert.assertEquals(new HashSet<>(productPage.getProductNamesAdded()),new HashSet<>(cartPage.getProductNamesInCart()),"Assertion failed due to name mismatch");

        Assert.assertEquals(new HashSet<>(productPage.getProduceDescAdded()),new HashSet<>(cartPage.getProductDescInCart()),"Assertion failed due to dec mismatch");

        Assert.assertEquals(new HashSet<>(productPage.getProductPriceAdded()),new HashSet<>(cartPage.getProductPriceInCart()),"Assertion failed due to price mismatch");

    }



    //Verify sum of product prices
    @Test
    public void verifyTotalPrice() throws Exception{
        driver.get(readConfigUtils.getBaseURL());

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserName(readConfigUtils.getUsername1());
        loginPage.enterPassword(readConfigUtils.getPassword());
        loginPage.clickLoginBtn();

        ProductPage productPage = new ProductPage(driver);
        productPage.verifySuccessfulLoginNavigation();
        productPage.addMultipleProductsToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.goToCart();
        cartPage.goToCheckoutPage();
        cartPage.enterFirstName(readConfigUtils.getFirstName());
        cartPage.enterLastName(readConfigUtils.getLastName());
        cartPage.enterZipCode(readConfigUtils.getZipCode());
        cartPage.clickContinueBtn();
        cartPage.verifyInputRedirection();
        cartPage.verifyPriceSubTotal();

    }



    //Verify tax calculation
    @Test
    public void verifyTaxCalculation() throws Exception{
        driver.get(readConfigUtils.getBaseURL());

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserName(readConfigUtils.getUsername1());
        loginPage.enterPassword(readConfigUtils.getPassword());
        loginPage.clickLoginBtn();

        ProductPage productPage = new ProductPage(driver);
        productPage.verifySuccessfulLoginNavigation();
        productPage.addMultipleProductsToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.goToCart();
        cartPage.goToCheckoutPage();
        cartPage.enterFirstName(readConfigUtils.getFirstName());
        cartPage.enterLastName(readConfigUtils.getLastName());
        cartPage.enterZipCode(readConfigUtils.getZipCode());
        cartPage.clickContinueBtn();
        cartPage.verifyInputRedirection();
        cartPage.verifyCalculatedTax();

    }





    //Verify Total amount correctness
    @Test
    public void verifyTotalAmount() throws Exception{
        driver.get(readConfigUtils.getBaseURL());

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserName(readConfigUtils.getUsername1());
        loginPage.enterPassword(readConfigUtils.getPassword());
        loginPage.clickLoginBtn();

        ProductPage productPage = new ProductPage(driver);
        productPage.verifySuccessfulLoginNavigation();
        productPage.addMultipleProductsToCart();

        CartPage cartPage = new CartPage(driver);
        cartPage.goToCart();
        cartPage.goToCheckoutPage();
        cartPage.enterFirstName(readConfigUtils.getFirstName());
        cartPage.enterLastName(readConfigUtils.getLastName());
        cartPage.enterZipCode(readConfigUtils.getZipCode());
        cartPage.clickContinueBtn();
        cartPage.verifyInputRedirection();
        cartPage.verifyPriceSubTotal();
        cartPage.verifyCalculatedTax();
        cartPage.verifyTotal();

    }



}
