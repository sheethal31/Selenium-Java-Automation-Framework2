package testCases;

import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductPage;
import testComponents.BaseTest;

/*
Verify the product name, description and price in the product listing page is same as that in product page.
Select 3 products randomly during run time so that different products will be selected each and every time the script is executed
*/

public class ProductListingDetailsTest extends BaseTest {

    @Test
    public void verifyProductDetails() throws Exception{

        driver.get(readConfigUtils.getBaseURL());

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUserName(readConfigUtils.getUsername1());
        loginPage.enterPassword(readConfigUtils.getPassword());
        loginPage.clickLoginBtn();

        ProductPage productPage = new ProductPage(driver);
        productPage.verifySuccessfulLoginNavigation();
        productPage.checkMultipleProductDetails();


    }
}
