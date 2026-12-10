package ar.org.icaro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InventoryPage extends BasePage
{
    private WebDriver driver;
    private WebDriverWait wait;
    private By pageTitle = By.className("title");
    private By CartButton = By.className("shopping_cart_link");
    private By addBackPack = By.id("add-to-cart-sauce-labs-backpack");
    private By addBikeLight = By.id("add-to-cart-sauce-labs-bike-light");
    private By addTshirtBtn = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
    private By menuHBtn = By.id("react-burger-menu-btn");
    private By logout = By.id("logout_sidebar_link");
    private By cartBadge = By.className("shopping_cart_badge");


    public InventoryPage(WebDriver driver){
        super(driver);
    }


    public boolean IsOnInventoryPage(){
        return waitforUrlContains("inventory");
    }
    public String GetTitle(){
        return getText(pageTitle);
    }

    public void addBackPackToCart(){
        click(addBackPack);
    }

    public void addBikeLightToCart(){
        click(addBikeLight);
    }

    //Metodos de navegacion
    public CartPage gotoCartPage(){
        click(CartButton);
        return new CartPage(driver);
    }

    public LoginPage logout(){

        click(menuHBtn);
        click(logout);
        waitforUrlContains("https://www.saucedemo.com/");
        return new LoginPage(driver);

    }

    public int getCartItem(){
        try{

            String badgeText = getText(cartBadge);
            return Integer.parseInt(badgeText);
        }
        catch (Exception e){
            return 0;
        }

    }






}
