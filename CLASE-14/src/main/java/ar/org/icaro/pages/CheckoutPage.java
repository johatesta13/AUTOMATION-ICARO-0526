package ar.org.icaro.pages;

import com.microsoft.playwright.Page;

public class CheckoutPage extends BasePage {

    //Localizadores (selectores CSS, ver la explicacion completa en BasePage)
    //"#" = por id (Selenium: By.id)   "." = por clase (Selenium: By.className)

    //Step 1 de la pagina de checkout: formulario con los datos
    private String pageTitle = ".title";               //titulo "Checkout: Your Information"
    private String firstNameField = "#first-name";     //campo nombre
    private String lastNameField = "#last-name";       //campo apellido
    private String postalCodeField = "#postal-code";   //campo codigo postal
    private String continueButton = "#continue";       //boton "Continue"
    private String cancelButton = "#cancel";           //boton "Cancel"
    //etiqueta[atributo='valor']: el h3 con data-test="error" (mensaje si falta algun dato)
    private String errorMessage = "h3[data-test='error']";
  //Step 2 de la pagina de checkout: resumen de la compra

    private String finishButton = "#finish";                    //boton "Finish"
    private String summarySubtotal = ".summary_subtotal_label"; //texto "Item total: $..."
    private String summaryTax = ".summary_tax_label";           //texto "Tax: $..."
    private String summarytotal = ".summary_total_label";       //texto "Total: $..."


    //Step 3 de la pagina de checkout: confirmacion
    private String confirmation = ".complete-header";   //titulo "Thank you for your order!"
    private String Textadicional = ".complete-text";    //texto debajo del titulo
    private String backHome = "#back-to-products";      //boton "Back Home"


    //Constructor
    public CheckoutPage(Page page){
        super(page);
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
        return new CartPage(page);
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
        return new InventoryPage(page);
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
