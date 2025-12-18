package testCases;

import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductPage;
import testComponents.BaseTest;

public class CartTest extends BaseTest {


    /*Verify Add to Cart functionality and remove from cart functionality
    (Add the above 3 products and remove 1)

     */

    @Test
    public void verifyCartFunctionality() throws Exception{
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
        cartPage.removeFromCart();
        cartPage.verifyCartItemCount();




    }
}
