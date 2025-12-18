package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.List;

public class CartPage {

    WebDriver driver;

    public CartPage(WebDriver driver){
        this.driver = driver;
    }

    double expectedTax;
    double expectedPriceSubTotal;
    double actualTax;
    double actualPriceSubTotal;


    By cartBtn = By.xpath("//a[@data-test='shopping-cart-link']");
    By removeFromCart = By.xpath("//button[text()='Remove']");
    By cartItemCount = By.xpath("//span[@data-test='shopping-cart-badge']");
    By checkoutBtn = By.id("checkout");
    By continueBtn = By.id("continue");
    By errorMsg = By.xpath("//h3[@data-test='error']");
    By checkoutOverviewPageTitle = By.xpath("//span[@data-test='title']");
    By firstNameField = By.id("first-name");
    By lastNameField =  By.id("last-name");
    By zipCodeField  = By.id("postal-code");
    By checkoutItemName = By.xpath("//div[@data-test='inventory-item-name']");
    By checkoutItemDesc = By.xpath("//div[@data-test='inventory-item-desc']");
    By checkoutItemPrice  = By.xpath("//div[@data-test='inventory-item-price']");
    By checkoutPriceSubTotal = By.xpath("//div[@data-test='subtotal-label']");
    By checkoutTax = By.xpath("//div[@data-test='tax-label']");
    By checkoutTotal = By.xpath("//div[@data-test='total-label']");
    By checkoutFinalBtn = By.id("finish");
    By checkoutCompleteTitle = By.xpath("//span[@data-test='title']");
    By checkoutCompleteImgIcon = By.xpath("//img[@alt='Pony Express']");
    By checkoutCompleteSuccessMsg = By.xpath("//h2[@data-test='complete-header']");
    By checkoutCompleteSuccessSubTxt = By.xpath("//div[@data-test='complete-text']");
    By backHomeBtn = By.id("back-to-products");



    public void goToCart(){
        driver.findElement(cartBtn).click();
    }
    public void removeFromCart() throws Exception{
        driver.findElements(removeFromCart).getFirst().click();
        //Thread.sleep(1000);
    }

    public void verifyCartItemCount(){
        String cartCount = driver.findElement(cartItemCount).getText();
        Assert.assertEquals(cartCount,"2");
    }

    public void goToCheckoutPage(){
        driver.findElement(checkoutBtn).click();

    }
    public void clickContinueBtn() throws Exception{
        driver.findElement(continueBtn).click();
        //Thread.sleep(1000);
    }

    public void enterFirstName(String firstName){
        driver.findElement(firstNameField).sendKeys(firstName);
    }

    public void enterLastName(String lastName){
        driver.findElement(lastNameField).sendKeys(lastName);
    }

    public void enterZipCode(String zip){
        driver.findElement(zipCodeField).sendKeys(zip);

    }

    public void verifyErrorMsgForEmptyFieldValidation(){
        String error = driver.findElement(errorMsg).getText();
        Assert.assertEquals(error,"Error: First Name is required");
    }

    public void emptyFirstNameFieldValidation(){
        String error = driver.findElement(errorMsg).getText();
        Assert.assertEquals(error,"Error: First Name is required");
    }

    public void emptyLastNameFieldValidation(){
        String error = driver.findElement(errorMsg).getText();
        Assert.assertEquals(error,"Error: Last Name is required");
    }

    public void emptyZipCodeFieldValidation(){
        String error = driver.findElement(errorMsg).getText();
        Assert.assertEquals(error,"Error: Postal Code is required");
    }

    public void verifyInputRedirection(){
        String pageTitle = driver.findElement(checkoutOverviewPageTitle).getText();
        Assert.assertEquals(pageTitle,"Checkout: Overview");

    }

    public List<String> getProductNamesInCart(){
        List<String> ProductNamesCartList = new ArrayList<>();
        List<WebElement> ProductNameWebElements = driver.findElements(checkoutItemName);

        for (WebElement item : ProductNameWebElements){
            ProductNamesCartList.add(item.getText());
        }
        return ProductNamesCartList;

    }

    public List<String> getProductDescInCart(){
        List<String> ProductDescCartList = new ArrayList<>();
        List<WebElement> ProductDescWebElements = driver.findElements(checkoutItemDesc);

        for (WebElement item : ProductDescWebElements){
            ProductDescCartList.add(item.getText());
        }
        return ProductDescCartList;

    }

    public List<Double> getProductPriceInCart(){
        List<Double> ProductPriceCartList = new ArrayList<>();
        List<WebElement> ProductPriceWebElements = driver.findElements(checkoutItemPrice);

        for (WebElement item : ProductPriceWebElements){
            //trim dolor and get price val
            double pricePerProduct = Double.parseDouble(item.getText().replace("$","").trim());
            ProductPriceCartList.add(pricePerProduct);
        }
        return ProductPriceCartList;

    }

    public void verifyPriceSubTotal(){
        expectedPriceSubTotal = 0.0;
        List<Double> ProductPrices = getProductPriceInCart();
        for (double item : ProductPrices){
            //trim dolor and get price val
            expectedPriceSubTotal+= item;
        }

        actualPriceSubTotal = Double.parseDouble(driver.findElement(checkoutPriceSubTotal).getText().replace("Item total: $","").trim());
        Assert.assertEquals(actualPriceSubTotal,expectedPriceSubTotal,"Assertion failed due to sub total mismatch");

    }

    ////calculated as item price * 1.08
    public void verifyCalculatedTax(){
        double gst = 0.08;
        double PriceSubTotal = Double.parseDouble(driver.findElement(checkoutPriceSubTotal).getText().replace("Item total: $","").trim());

        expectedTax = Math.round((PriceSubTotal*gst)*100.0)/100.0;

        actualTax =  Double.parseDouble(driver.findElement(checkoutTax).getText().replace("Tax: $","").trim());
        Assert.assertEquals(actualTax,expectedTax, "Assertion failed due to tax mismatch");

    }

    public void verifyTotal(){
        double actualTotal = Double.parseDouble(driver.findElement(checkoutTotal).getText().replace("Total: $","").trim());
        double expectedTotal = actualPriceSubTotal + actualTax;
        Assert.assertEquals(actualTotal,expectedTotal);

    }

    public void clickCheckoutFinishBtn(){
        driver.findElement(checkoutFinalBtn).click();
    }

    public void verifyCheckoutCompletePageTitle(){
        Assert.assertEquals(driver.findElement(checkoutCompleteTitle).getText(),"Checkout: Complete!");

    }

    public void verifyCheckoutCompleteContent(){
        Assert.assertTrue(driver.findElement(checkoutCompleteImgIcon).isDisplayed(),"Missing order success icon");
        Assert.assertEquals(driver.findElement(checkoutCompleteSuccessMsg).getText(),"Thank you for your order!");
        Assert.assertTrue(driver.findElement(checkoutCompleteSuccessSubTxt).isDisplayed(), "Missing order success sub text");

    }

    public void clickBackHomeBtn(){
        driver.findElement(backHomeBtn).click();
    }



}
