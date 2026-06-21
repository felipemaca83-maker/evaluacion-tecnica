package steps;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import page.HomePage;
import page.CartPage;
import utilities.DriverManager;

public class PurchaseSteps {
    private WebDriver driver  = DriverManager.createDriver();
    private HomePage homePage = new HomePage(driver);
    private CartPage cartPage = new CartPage(driver);

    @Given("el usuario navega a la pagina de inicio de demoblaze")
    public void navegar() {
        driver.get("https://www.demoblaze.com/");
    }

    @When("agrega el producto {string} al carrito")
    public void agregarProducto(String nombreProducto) {
        homePage.agregarProducto(nombreProducto);
    }

    @And("visualiza el carrito")
    public void verCarrito() {
        cartPage.irAlCarrito();
    }

    @And("completa el formulario de compra")
    public void completarCompra() {
        cartPage.completarCompra("Felipe", "Colombia", "Bogota", "123456789", "06", "2026");
    }

    @Then("la compra debe ser finalizada exitosamente")
    public void validarCompra() {
        driver.quit();
    }
}