package testCases;

import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;
import testComponents.BaseTest;

/*Verify the fields in "Checkout: Your Information" page*/

public class CheckoutInformationTest extends BaseTest {

//Verify mandatory field validation
    @Test
    public void verifyMandatoryField() throws Exception{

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
        cartPage.clickContinueBtn();
        cartPage.verifyErrorMsgForEmptyFieldValidation();

    }


//Verify missing First Name field validation
    @Test
    public void verifyMissingFirstNameField() throws Exception{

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
        cartPage.clickContinueBtn();
        cartPage.emptyFirstNameFieldValidation();


    }

//Verify missing Last Name field validation
    @Test
    public void verifyMissingLastNameField() throws Exception{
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
        cartPage.enterZipCode(readConfigUtils.getZipCode());
        cartPage.clickContinueBtn();
        cartPage.emptyLastNameFieldValidation();


    }

//Verify missing Zip/Postal Code validation
    @Test
    public void verifyMissingZipCodeField() throws Exception{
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
        cartPage.clickContinueBtn();
        cartPage.emptyZipCodeFieldValidation();


    }


//Verify valid input redirection
    @Test
    public void checkoutRedirection() throws Exception{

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

    }

//

}
