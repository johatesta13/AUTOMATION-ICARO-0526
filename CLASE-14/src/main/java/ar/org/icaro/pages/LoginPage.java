package ar.org.icaro.pages;

import com.microsoft.playwright.Page;

public class LoginPage extends BasePage {


    //url
    private static final String url = "https://www.saucedemo.com/";
    //Localizadores
    //Son Strings con selectores CSS (ver la explicacion completa en BasePage)
    //"#" adelante significa que buscamos por id
    private String usernameField = "#user-name";      //<input id="user-name">      Selenium: By.id("user-name")
    private String passwordField = "#password";       //<input id="password">       Selenium: By.id("password")
    private String loginButton = "#login-button";     //<input id="login-button">   Selenium: By.id("login-button")
    //etiqueta[atributo='valor']: un h3 que tenga el atributo data-test="error"
    private String mensajeError = "h3[data-test='error']"; //Selenium: By.cssSelector("h3[data-test='error']")

    //Constructor
    public LoginPage(Page page){
        super(page);
    }

    // Metodos

    public LoginPage goTO(){
        page.navigate(url);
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
        return new InventoryPage(page);
    }


    public InventoryPage LoginAs(String username, String password){
        enterUsername(username).enterPassword(password).clickBotonLogin();
        return new InventoryPage(page);
    }


    public LoginPage loginExpectingError(String username, String password){
        enterUsername(username).enterPassword(password);
        click(loginButton);
        return this;
    }

    //Metodos de verificacion

    public boolean isOnLoginPage(){
        return isElementVisble(loginButton);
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
