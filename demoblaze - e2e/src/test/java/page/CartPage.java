package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By cartMenu      = By.id("cartur");
    private By placeOrderBtn = By.xpath("//button[text()='Place Order']");
    private By nameField     = By.id("name");
    private By countryField  = By.id("country");
    private By cityField     = By.id("city");
    private By cardField     = By.id("card");
    private By monthField    = By.id("month");
    private By yearField     = By.id("year");
    private By purchaseBtn   = By.xpath("//button[text()='Purchase']");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void irAlCarrito() {
        driver.findElement(cartMenu).click();
    }

    public void completarCompra(String nombre, String pais, String ciudad, String tarjeta, String mes, String anio) {
        wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).sendKeys(nombre);
        driver.findElement(countryField).sendKeys(pais);
        driver.findElement(cityField).sendKeys(ciudad);
        driver.findElement(cardField).sendKeys(tarjeta);
        driver.findElement(monthField).sendKeys(mes);
        driver.findElement(yearField).sendKeys(anio);

        driver.findElement(purchaseBtn).click();
    }
}