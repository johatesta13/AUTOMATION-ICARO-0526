package ar.org.icaro;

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

public class LoginPOM_SauceDemoTest {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;
    private LoginPage loginPage;

    @BeforeMethod
    public void SetUp(){
        //No hace falta WebDriverManager: Playwright descarga sus propios navegadores la primera vez
        playwright = Playwright.create();

        //setHeadless(false) para VER el navegador (por defecto Playwright corre sin ventana)
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(false)
                .setArgs(List.of("--start-maximized")));

        //El context es como una ventana incognito nueva: sin cookies ni contraseñas guardadas,
        //por eso no aparece el popup "Cambia tu contraseña" y no hacen falta las ChromeOptions
        //setViewportSize(null) para que use el tamaño de la ventana maximizada
        context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
        page = context.newPage(); //abre la pestaña

        loginPage = new LoginPage(page);
        loginPage.goTO();


    }

    @AfterMethod
    public void TearDown(){
        //Cerrando playwright se cierran tambien el browser, el context y la page
        if (playwright !=null){
            playwright.close();
        }
    }

    @Test(priority = 1, description = "Validar Login")
    public void ValidarLogin(){
        InventoryPage inventoryPage = loginPage.LoginAs("standard_user","secret_sauce");
        Assert.assertTrue(inventoryPage.IsOnInventoryPage(),"Deberia estaer en la pagina principal (inventario)");
        Assert.assertEquals(inventoryPage.GetTitle(),"Products","El titulo no es el esperado (Products)");
        System.out.println("Login exitoso, estamos en la pagina de inventario");

    }

    @Test(priority = 2, description = "Validar Login Fallido")
    public void ValidarLoginFallido(){
        loginPage.loginExpectingError("standard_user","secret_sauce123");
        Assert.assertTrue(loginPage.isOnLoginPage(),"Deberia permanecer en la pagina de login");
        Assert.assertEquals(loginPage.getErrorMessageText(),
                "Epic sadface: Username and password do not match any user in this service",
                "El mensaje no es el esperado");
        System.out.println("Login fallido, estamos en la pagina de login y se muestra el mensaje de error esperado");


    }


    @Test(priority = 3, description = "Validar Login con usuario bloqueado")
    public void ValidarLoginUserBloqueado(){
        loginPage.loginExpectingError("locked_out_user","secret_sauce");
        Assert.assertTrue(loginPage.isOnLoginPage(),"Deberia permanecer en la pagina de login");
        Assert.assertEquals(loginPage.getErrorMessageText(),
                "Epic sadface: Sorry, this user has been locked out.",
                "El mensaje no es el esperado");

        System.out.println("Login fallido, estamos en la pagina de login y " +
                "se muestra el mensaje de error esperado para usuario bloqueado");


    }




}
