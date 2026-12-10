package ar.org.icaro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {


    //url
    private static final String url = "https://www.saucedemo.com/";
    //Localizadores
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By mensajeError = By.cssSelector("h3[data-test='error']");

    //Constructor
    public LoginPage(WebDriver driver){
        super(driver);
    }

    // Metodos

    public LoginPage goTO(){
        driver.get(url);
        return this;
    }

    public LoginPage enterUsername(String username){
       type(usernameField,username);
        return this;
    }

    public LoginPage enterPassword(String password){
       type(passwordField,password);
        return this;
    }

    public InventoryPage clickBotonLogin(){
        click(loginButton);
        return new InventoryPage(driver);
    }


    public InventoryPage LoginAs(String username, String password){
        enterUsername(username).enterPassword(password).clickBotonLogin();
        return new InventoryPage(driver);
    }


    public LoginPage loginExpectingError(String username, String password){
        enterUsername(username).enterPassword(password);
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        return this;
    }

    //Metodos de verificacion

    public boolean isOnLoginPage(){
        try {
            return  wait.until(ExpectedConditions.visibilityOfElementLocated(loginButton)).isDisplayed();
        }
        catch (TimeoutException e){
            return false;
        }
    }

    public boolean isErrorMessageDisplayed(){
       return isElementVisble(mensajeError);
    }

    public String getErrorMessageText(){
        return getText(mensajeError);
    }

    public boolean isUsernameFieldDisplayed(){
        return isElementVisble(usernameField);
    }
    public boolean isPasswordFieldDisplayed(){
        return isElementVisble(passwordField);
    }

    public boolean isLoginButtonDisplayed(){
        return isElementVisble(loginButton);
    }


}
