package ar.org.icaro.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    //Localizadores
    private By pageTitle = By.className("title");
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By cancelButton = By.id("cancel");
    private By errorMessage = By.cssSelector("h3[data-test='error']");
  //Step 2 de la pagina de checkout

    private By finishButton = By.id("finish");
    private By summarySubtotal =By.className("summary_subtotal_label");
    private By summaryTax = By.className("summary_tax_label");
    private By summarytotal = By.className("summary_total_label");


    //Step 3 de la pagina de checkout
    private By confirmation = By.className("complete-header");
    private By Textadicional = By.className("complete-text");
    private By backHome = By.id("back-to-products");


    //Constructor
    public CheckoutPage(WebDriver driver){
        super(driver);
    }

    //Metodos
    public boolean isCheckoutPage(){
        return waitforUrlContains("checkout-step-one.html");
    }

    public String GetTitle(){
        return getText(pageTitle);
    }

    //Metodos del primer step del checkout
    public CheckoutPage enterFirstName(String firsName){

        type(firstNameField,firsName);
        return this;
    }

    public CheckoutPage enterLastName(String lastName){
        type(lastNameField,lastName);
        return this;
    }

    public CheckoutPage enterPostalCode(String postalCode){
        type(postalCodeField,postalCode);
        return this;
    }

    public CartPage clickCancelBtn(){
        click(cancelButton);
        return new CartPage(driver);
    }

    public CheckoutPage clickContinueBtn(){
        click(continueButton);
        return this;
    }

    public CheckoutPage completeFormCheckout(String firstName, String lastName, String postalCode){
        enterFirstName(firstName).enterLastName(lastName).enterPostalCode(postalCode).clickContinueBtn();
        return this;
    }

// STEP DOS DEL CHECKOUT

    public CheckoutPage clicFinishBtn(){
        click(finishButton);
        return this;
    }

    public String getSummarySubtotal(){
        return getText(summarySubtotal);
    }
    public String getSummaryTax(){
        return getText(summaryTax);
    }
    public String getSummaryTotal(){
        return getText(summarytotal);
    }


 // step tres del checkout

    public boolean isConfirmationPage(){
        return waitforUrlContains("checkout-complete.html");
    }

    public String getConfirmationText(){
        return getText(confirmation);
    }

    public String getConfirmationAdditionalText(){
        return getText(Textadicional);
    }

    public InventoryPage clickBackHomeBtn(){
        click(backHome);
        return new InventoryPage(driver);
    }

    //METODOS DE VERIFICACION

    public  boolean isOrderComplete(){
        try {
           String mensaje = getConfirmationText();
           return mensaje.contains("Thank you");
        }
        catch (Exception e){
            return false;
        }
    }


    public boolean isErrorMessageDisplayed(){
        return isElementVisble(errorMessage);
    }


}
