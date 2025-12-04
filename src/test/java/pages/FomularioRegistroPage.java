package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import steps.World;
import utilities.AgregarTexto;
import utilities.Logs;
import utilities.WaitUtils;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FomularioRegistroPage {
    WebDriver driver;

    public FomularioRegistroPage(World world) {
        this.driver = world.driver;
    }

    public void completarFormulario(String nombre, String apellido, String password, String puestoDeseado, String lugar) {
        By inputNombre = By.id("Name");
        By inputApellido = By.id("SurName");
        By inputPassword = By.id("Password");
        By inputPuestoDeseado = By.id("Cargo");
        By ListDepartamento = By.id("dropdown-locations");
        By inputDepartamento = By.xpath(String.format("//li[text()='%s']", lugar));
        By botonContinuar = By.id("continueButton");

        Logs.info("Esperando a que los campos del formulario estén presentes");
        WaitUtils.waitPresent(driver, inputNombre);
        WaitUtils.waitPresent(driver, inputApellido);
        WaitUtils.waitPresent(driver, inputPassword);
        WaitUtils.waitPresent(driver, inputPuestoDeseado);

        Logs.info("Completando el formulario de registro");
        AgregarTexto.en(driver, inputNombre, nombre);
        AgregarTexto.en(driver, inputApellido, apellido);
        AgregarTexto.en(driver, inputPassword, password);
        AgregarTexto.en(driver, inputPuestoDeseado, puestoDeseado);

        WaitUtils.waitClickable(driver, ListDepartamento).click();
        WebElement elemento = WaitUtils.waitVisible(driver, inputDepartamento);
        // Scroll hacia el elemento
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", elemento);
        elemento.click();

        Logs.info("Presionando el botón continuar en el formulario de registro");
        WaitUtils.waitClickable(driver, botonContinuar).click();
    }

    public void validarErrorCaptcha(String textoError) {

        Logs.info("Validando el mensaje de error del captcha");
        By errorCaptcha = By.xpath(String.format("//span[normalize-space(text())='%s']", textoError));

        String mensajeError = WaitUtils.waitVisible(driver, errorCaptcha).getText();

        Logs.info("Mensaje mostrado: " + mensajeError);
        assertEquals(textoError, mensajeError);
    }
}
