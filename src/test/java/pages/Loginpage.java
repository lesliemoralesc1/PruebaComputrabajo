package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import steps.World;
import utilities.AgregarTexto;
import utilities.Logs;
import utilities.WaitUtils;

public class Loginpage {

    private WebDriver driver;

    public Loginpage(World world) {
        this.driver = world.driver;
    }

    public void ingresarEmail(String email) {
        By correo = By.id("Email");
        By botonContinuar = By.id("continueWithMailButton");

        Logs.info("Ingresando email: " + email);
        AgregarTexto.en(driver, correo, email);
        WaitUtils.waitClickable(driver, botonContinuar).click();
    }
}
