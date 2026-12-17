package ar.org.icaro.pages;

import com.microsoft.playwright.Page;

public class InventoryPage extends BasePage
{
    //Localizadores (selectores CSS, ver la explicacion completa en BasePage)
    //"." adelante significa que buscamos por clase -> Selenium: By.className(...)
    private String pageTitle = ".title";                //<span class="title">Products</span>
    private String CartButton = ".shopping_cart_link";  //el icono del carrito arriba a la derecha
    private String cartBadge = ".shopping_cart_badge";  //el numerito rojo con la cantidad de productos

    //"#" adelante significa que buscamos por id -> Selenium: By.id(...)
    private String addBackPack = "#add-to-cart-sauce-labs-backpack";      //boton "Add to cart" de la mochila
    private String addBikeLight = "#add-to-cart-sauce-labs-bike-light";   //boton "Add to cart" de la luz de bici
    private String addTshirtBtn = "#add-to-cart-sauce-labs-bolt-t-shirt"; //boton "Add to cart" de la remera
    private String menuHBtn = "#react-burger-menu-btn";  //menu hamburguesa (las 3 rayitas)
    private String logout = "#logout_sidebar_link";      //opcion "Logout" dentro del menu


    public InventoryPage(Page page){
        super(page);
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
        return new CartPage(page);
    }

    public LoginPage logout(){

        click(menuHBtn);
        click(logout);
        waitforUrlContains("https://www.saucedemo.com/");
        return new LoginPage(page);

    }

    public int getCartItem(){
        //Si el carrito esta vacio el badge no existe, count() no espera: devuelve 0 al instante
        if (page.locator(cartBadge).count() == 0){
            return 0;
        }
        return Integer.parseInt(getText(cartBadge));
    }






}
