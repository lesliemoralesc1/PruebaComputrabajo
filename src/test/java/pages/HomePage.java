package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import steps.World;
import utilities.Logs;
import utilities.WaitUtils;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class HomePage {

    private WebDriver driver;
    private By inputLugar = By.id("place-search-input");
    private By botonBuscarEmpleos = By.id("search-button");

    public HomePage(World world) {
        this.driver = world.driver;
    }

    public void buscarPorUbicacion(String lugar) {
        WaitUtils.waitPresent(driver, inputLugar);
        driver.findElement(inputLugar).clear();
        driver.findElement(inputLugar).sendKeys(lugar);
        WaitUtils.waitClickable(driver, botonBuscarEmpleos);
        driver.findElement(botonBuscarEmpleos).click();
    }

    public void validarPagina(String urlEsperada) {
        String urlActual = driver.getCurrentUrl();
        Logs.debug("URL actual: " + urlActual);

        assertTrue(
                urlActual.startsWith(urlEsperada),
                String.format("La URL actual no inicia con la URL esperada. Esperada: %s | Actual: %s",
                        urlEsperada, urlActual)
        );
    }
}
