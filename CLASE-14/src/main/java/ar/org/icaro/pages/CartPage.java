package ar.org.icaro.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CartPage extends BasePage {

    //Localizadores (selectores CSS, ver la explicacion completa en BasePage)
    private String pageTitle = ".title";                  //por clase -> Selenium: By.className("title")
    private String checkoutBtn = "#checkout";             //por id    -> Selenium: By.id("checkout")
    private String continueShopBtn = "#continue-shopping";//por id    -> Selenium: By.id("continue-shopping")

    //FIND ELEMENTS: en Selenium usabamos driver.findElements() para traer una lista.
    //En Playwright no hay diferencia: un mismo locator puede apuntar a VARIOS elementos
    //y despues usamos .count(), .first(), .nth(1) o .all() segun lo que necesitemos
    private String cart_items = ".cart_item";             //cada fila de producto del carrito

    //Remove btn, hacemos por css selector para borrar cualquier elemento
    //no uno en particular
    //button[id^='remove'] = un boton cuyo id EMPIEZA CON "remove" (^= significa "empieza con")
    //asi agarra remove-sauce-labs-backpack, remove-sauce-labs-bike-light, etc.
    private String removeBtn = "button[id^='remove']";

    private String itemName = ".inventory_item_name";     //por clase: nombre de cada producto

    private String itemPrices = ".inventory_item_price";  //por clase: precio de cada producto



    public CartPage(Page page){
        super(page);
    }


    public boolean isOnCartPage(){
        return waitforUrlContains("cart");


    }

    public String GetTitle(){
        return getText(pageTitle);
    }



    public  int getCartItemsCount()
    {
        return page.locator(cart_items).count();
    }

    public boolean IsCartEmpty()
    {
        return getCartItemsCount() == 0;
    }

    //Redireccion a otras paginas

    public InventoryPage continueShopping(){
        click(continueShopBtn);
        return new InventoryPage(page);
    }

    public CheckoutPage ClickcheckoutBtn(){
        click(checkoutBtn);
        return new CheckoutPage(page);
    }


    //Remover los items del carrito
    public CartPage RemoveAllItemsFromCart(){
        //Cada click saca un boton de la pagina, por eso clickeamos siempre el primero hasta que no quede ninguno
        Locator remove = page.locator(removeBtn);
        while (remove.count() > 0){
            remove.first().click();
        }
        return this;
    }








}
