package ar.org.icaro;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.SkipException;
import org.testng.annotations.*;

import java.lang.reflect.Method;
import java.util.Map;

public class LoginPaymentsApiTest {

    private Playwright playwright;
    private APIRequestContext request;   // es como Postman: el que hace los requests
    private String token;

    // =====================================================================
    // METODOS DE AYUDA (los usan todos los tests de abajo)
    // =====================================================================

    // Imprime la respuesta como la muestra Postman: metodo, url, status y body
    private void mostrarRespuesta(String metodo, APIResponse response) {
        System.out.println(metodo + " " + response.url());
        System.out.println("Status: " + response.status() + " " + response.statusText());
        System.out.println("Body de la respuesta:");
        System.out.println(jsonLindo(response.text()));
        System.out.println("----------------------------------------------------------");
    }

    // Imprime una validacion que paso, como los checks verdes de "Test Results" en Postman
    private void check(String mensaje) {
        System.out.println("   ✔ " + mensaje);
    }

    // La API devuelve el JSON todo en una linea. Esto lo acomoda con sangria (vista "Pretty" de Postman)
    private String jsonLindo(String texto) {
        try {
            return new GsonBuilder().setPrettyPrinting().create().toJson(JsonParser.parseString(texto));
        } catch (Exception e) {
            return texto; // si no es un JSON, lo mostramos como vino
        }
    }

    // Convierte el texto de la respuesta en un JSON para poder leer sus campos
    private JsonObject leerJson(APIResponse response) {
        return JsonParser.parseString(response.text()).getAsJsonObject();
    }

    // Arma el body de un pago
    private Map<String, Object> pago(int monto) {
        return Map.of("orderId", "ORD-1001", "amount", monto, "method", "credit_card");
    }

    // =====================================================================
    // ANTES Y DESPUES
    // =====================================================================

    // Se ejecuta UNA vez antes de todos los tests: prepara el "Postman"
    @BeforeClass
    public void iniciar() {
        playwright = Playwright.create();
        request = playwright.request().newContext(
            new APIRequest.NewContextOptions()
                .setBaseURL("https://api.qaautomationlabs.com")          // la parte de la URL que se repite
                .setExtraHTTPHeaders(Map.of("Accept", "application/json"))); // header que va en todos los requests
    }

    // Se ejecuta antes de CADA test: imprime el nombre del test
    @BeforeMethod
    public void antesDeCadaTest(Method metodo) {
        System.out.println();
        System.out.println("==========================================================");
        System.out.println("▶ TEST: " + metodo.getName());
        System.out.println("==========================================================");
    }

    // Se ejecuta despues de CADA test: dice si paso, fallo o se salteo
    @AfterMethod(alwaysRun = true)
    public void despuesDeCadaTest(ITestResult resultado) {
        if (resultado.getStatus() == ITestResult.SUCCESS) {
            System.out.println("✅ PASS: " + resultado.getName());
        } else if (resultado.getStatus() == ITestResult.SKIP) {
            System.out.println("⏭ SKIP: " + resultado.getName());
        } else {
            System.out.println("❌ FAIL: " + resultado.getName());
        }
    }

    // Se ejecuta UNA vez al final: cierra todo
    @AfterClass(alwaysRun = true)
    public void cerrar() {
        if (playwright != null) playwright.close();
    }

    // =====================================================================
    // TESTS DE LOGIN
    // =====================================================================

    @Test
    public void loginCorrecto() {
        APIResponse response = request.post("/v1/auth/login",
            RequestOptions.create().setData(
                Map.of("email", "qa@demo.io", "password", "Password123")));
        mostrarRespuesta("POST", response);

        Assert.assertEquals(response.status(), 200);
        check("Status code es 200");

        // guardamos el token para usarlo en el test siguiente
        token = leerJson(response).getAsJsonObject("data")
            .get("accessToken").getAsString();
        check("Se recibio el accessToken");
    }

    @Test(dependsOnMethods = "loginCorrecto")
    public void verMiUsuario() {
        APIResponse response = request.get("/v1/auth/me",
            RequestOptions.create().setHeader("Authorization", "Bearer " + token));
        mostrarRespuesta("GET", response);

        Assert.assertEquals(response.status(), 200);
        check("Status code es 200, el token es valido");
    }

    // =====================================================================
    // TESTS DE PAYMENTS
    // =====================================================================

    @Test
    public void listarPagos(){

        APIResponse response = request.get("/v1/payments", RequestOptions.create().setQueryParam("limit","5"));
        mostrarRespuesta("GET",response);
        Assert.assertEquals(response.status(),200);
        check("EL METODO PASO CON UN 200");


    }

    @Test
    public void VerPago(){
        APIResponse response = request.get("/v1/payments/20");
        mostrarRespuesta("GET",response);
        Assert.assertEquals(response.status(),200);
        check("EL METODO PASO CON UN 200");
    }


    @Test
    public void CrearPago(){
        APIResponse response = request.post("v1/payments",RequestOptions.create().setData(pago(1000)));
        mostrarRespuesta("POST",response);
        Assert.assertEquals(response.status(),201);
        check("EL METODO PASO CON UN 201");
    }



    @Test
    public void modificarMonto() {
        APIResponse response = request.patch("/v1/payments/1",
            RequestOptions.create().setData(Map.of("amount", 2500)));
        mostrarRespuesta("PATCH", response);

        Assert.assertEquals(response.status(), 200);
        check("Status code es 200, se modifico solo el monto del pago 1");
    }

    @Test
    public void borrarPago() {
        APIResponse response = request.delete("/v1/payments/1");
        mostrarRespuesta("DELETE", response);

        Assert.assertTrue(response.ok(), "Status: " + response.status());
        check("Status code es 2xx, el pago 1 se borro");
    }

    // =====================================================================
    // EJEMPLO DE TEST SKIPPEADO
    // =====================================================================

    // SkipException corta el test y TestNG lo marca como SKIP (no como FAIL)
    // En el resumen final aparece en "Skips: 1"
    @Test
    public void ejemploTestSkippeado() {
        throw new SkipException("Este test se saltea a proposito, es solo un ejemplo");
    }
}
