package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import steps.World;
import utilities.WaitUtils;

public class PaisesPage {
    private WebDriver driver;

    public PaisesPage(World world) {
        this.driver = world.driver;
    }

    public void seleccionarPais(String pais) {
        WaitUtils.waitClickable(driver, By.id(pais + "link")).click();
    }
}
