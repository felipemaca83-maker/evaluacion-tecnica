package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;
    private By addToCartBtn = By.linkText("Add to cart");
    private By homeLink     = By.id("nava");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void agregarProducto(String nombreProducto) {

        driver.findElement(By.linkText(nombreProducto)).click();
        wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
        wait.until(ExpectedConditions.alertIsPresent()).accept();
        driver.findElement(homeLink).click();
    }
}