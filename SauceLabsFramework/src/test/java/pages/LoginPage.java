package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LoginPage {

 WebDriver driver;

 public LoginPage(WebDriver driver) {
        this.driver = driver;
        }

    By userNameTxtBox = By.id("user-name");
    By passwordTxtBox = By.id("password");
    By loginBtn = By.id("login-button");
    By error = By.xpath("//h3[@data-test='error']");

    public void enterUserName(String username){
        driver.findElement(userNameTxtBox).sendKeys(username);
    }


    public void enterPassword(String password){
        driver.findElement(passwordTxtBox).sendKeys(password);
    }

    public void clickLoginBtn() throws Exception{

        driver.findElement(loginBtn).click();
        //Thread.sleep(1000);
    }

    public void verifyLoginUnsuccessfulErrorMessage(){
        String errorMsg =  driver.findElement(error).getText();
        Assert.assertEquals(errorMsg,"Epic sadface: Username and password do not match any user in this service");
    }

    public void verifyMsgForLockedUser(){
        String lockedErrorMsg = driver.findElement(error).getText();
        Assert.assertEquals(lockedErrorMsg,"Epic sadface: Sorry, this user has been locked out.");
    }

    public void verifyMissingPasswordError(){
        String missingPasswordError = driver.findElement(error).getText();
        Assert.assertEquals(missingPasswordError,"Epic sadface: Password is required");
    }
}
