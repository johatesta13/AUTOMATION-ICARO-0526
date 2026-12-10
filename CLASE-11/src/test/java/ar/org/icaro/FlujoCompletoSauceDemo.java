package ar.org.icaro;

import ar.org.icaro.pages.CartPage;
import ar.org.icaro.pages.CheckoutPage;
import ar.org.icaro.pages.InventoryPage;
import ar.org.icaro.pages.LoginPage;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.checkerframework.checker.units.qual.A;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FlujoCompletoSauceDemo {

    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeMethod
    public void SetUp(){
        //ACA se busca la version compatible con el navegador y descarga automaticamente, la guarda en cache
        WebDriverManager.chromedriver().setup();


        //Crear la instancia del navegador, esto va a abrir una nueva pestaña del navegador


        driver = new ChromeDriver();

        //Maximizar la ventana

        driver.manage().window().maximize();

        loginPage = new LoginPage(driver);

    }

    @AfterMethod
    public void tearDown() throws InterruptedException{

        Thread.sleep(3000);

        if(driver !=null){
            driver.quit();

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
