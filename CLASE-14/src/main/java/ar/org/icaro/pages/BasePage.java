package ar.org.icaro.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.TimeoutError;
import com.microsoft.playwright.options.WaitForSelectorState;

import java.util.regex.Pattern;

public class BasePage {

    //En Playwright no hay WebDriver ni WebDriverWait: todo se hace con "Page"
    //y cada accion espera sola a que el elemento este listo (auto-wait)
    protected Page page;

    public BasePage(Page page){
        this.page=page;
    }

    /*
     * COMO SE DEFINEN LOS LOCALIZADORES EN PLAYWRIGHT
     * En Selenium usabamos objetos By (By.id, By.className, By.cssSelector).
     * En Playwright el localizador es un String con un selector CSS,
     * y se lo pasamos a page.locator("...") para encontrar el elemento.
     *
     *   Selenium                                  Playwright (CSS)
     *   By.id("login-button")                ->   "#login-button"         (# = id)
     *   By.className("title")                ->   ".title"                (. = clase)
     *   By.cssSelector("h3[data-test='error']") -> "h3[data-test='error']" (igual, ya era CSS)
     *   By.cssSelector("button[id^='remove']")  -> "button[id^='remove']"  (^= "empieza con")
     *
     * Otros que tambien acepta page.locator():
     *   "text=Products"          -> por el texto visible
     *   "//button[@id='finish']" -> XPath (si empieza con // Playwright lo detecta solo)
     *
     * Ademas Playwright tiene localizadores "por rol", que se escriben directo con page:
     *   page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login"))
     *   page.getByPlaceholder("Username")
     *   page.getByText("Products")
     *
     * Importante: page.locator() NO busca el elemento en el momento (no es como findElement).
     * Lo busca recien cuando hacemos una accion (click, fill, innerText...) y ahi espera solo
     * a que este visible y habilitado. Por eso no necesitamos WebDriverWait.
     */
    protected void click (String locator) {
        page.locator(locator).click();
    }

    protected void type(String locator, String text) {
        //fill() limpia el campo y escribe, equivale a clear() + sendKeys()
        page.locator(locator).fill(text);
    }

    protected String getText(String locator) {
        return page.locator(locator).innerText();
    }

    protected boolean isElementVisble(String locator){
        try {
            page.locator(locator).waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
            return true;

        }
        catch (TimeoutError e){
            return false;
        }
    }

    protected boolean waitforUrlContains(String urlFraction){
        try {
            page.waitForURL(Pattern.compile(".*" + Pattern.quote(urlFraction) + ".*"));
            return true;
        }
        catch (TimeoutError e){
            return false;
        }
    }

    protected String getcurrentUrl(){
        return page.url();
    }



}
