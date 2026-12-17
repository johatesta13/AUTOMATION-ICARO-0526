package ar.org.icaro;

import ar.org.icaro.pages.CartPage;
import ar.org.icaro.pages.CheckoutPage;
import ar.org.icaro.pages.InventoryPage;
import ar.org.icaro.pages.LoginPage;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class FlujoCompletoSauceDemo {

    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;
    private LoginPage loginPage;

    @BeforeMethod
    public void SetUp(){
        //Crea Playwright, la primera vez descarga los navegadores automaticamente
        playwright = Playwright.create();


        //Abre el navegador visible y maximizado


        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setArgs(List.of("--start-maximized")));

        context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
        page = context.newPage();

        loginPage = new LoginPage(page);
        loginPage.goTO();

    }

    @AfterMethod
    public void tearDown(){

        //En vez de Thread.sleep, waitForTimeout de Playwright (solo para ver el final del test)
        page.waitForTimeout(3000);

        if(playwright !=null){
            playwright.close();

        }
    }

    @Test
    public void CompraCompletaE2E(){


        System.out.println("PASO 1: Login");
        InventoryPage inventoryPage = loginPage.LoginAs("standard_user","secret_sauce");
        Assert.assertTrue(inventoryPage.IsOnInventoryPage(),"Deberia estar en la pagina de inventario");
        System.out.println("Login exitoso, Estoy en la pag de inventario");


        System.out.println("PASO 2: AGREGANDO PRODUCTOS AL CARRITO");
        inventoryPage.addBackPackToCart();
        inventoryPage.addBikeLightToCart();
        Assert.assertEquals(inventoryPage.getCartItem(),2,"Deberia haber 2 productos en el carrito");
        System.out.println("Se agregaron 2 productos al carrito");

        System.out.println("PASO 3 IR AL CARRITO");
        CartPage cartPage = inventoryPage.gotoCartPage();
        Assert.assertTrue(cartPage.isOnCartPage(),"Deberia estar en la pagina del carrito");
        Assert.assertEquals(cartPage.getCartItemsCount(),2,"Deberia haber 2 productos en el carrito");
        System.out.println("Estoy en la pagina del carrito y hay 2 productos en el carrito");

        System.out.println("PASO 4 PROCEDER AL CHECKOUT");
        CheckoutPage checkoutPage = cartPage.ClickcheckoutBtn();
        System.out.println("Estoy en checout");

        System.out.println("PASO 5: LLENANDO DATOS DEL CHECKOUT");
        checkoutPage.completeFormCheckout("Johana","Testa","1234");
        System.out.println("Informacion del checkout completada");
        checkoutPage.clicFinishBtn();
        Assert.assertTrue(checkoutPage.isOrderComplete(),"Deberia estar en la pagina de confirmacion del checkout");
        System.out.println("Checkout completado, estoy en la pagina de confirmacion del checkout");
        Assert.assertEquals(checkoutPage.getConfirmationText(),"Thank you for your order!",
                "El mensaje de confirmacion no es el esperado");



    }
}
