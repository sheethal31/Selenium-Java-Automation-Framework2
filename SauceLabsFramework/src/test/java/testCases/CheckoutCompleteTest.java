package testCases;

import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;
import testComponents.BaseTest;

public class CheckoutCompleteTest extends BaseTest {


    /*Verify "Checkout: Complete!" page and Back to Home*/
    @Test
    public void verifyCheckOutCompletePage() throws Exception{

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
        cartPage.clickCheckoutFinishBtn();
        cartPage.verifyCheckoutCompletePageTitle();
        cartPage.verifyCheckoutCompleteContent();
        cartPage.clickBackHomeBtn();
        // verifies whether user is redirected to product listing page after clicking 'Home' btn
        productPage.verifySuccessfulLoginNavigation();

    }

}
