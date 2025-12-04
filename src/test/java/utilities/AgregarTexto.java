package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AgregarTexto {
    public static void en(WebDriver driver, By locator, String texto) {
        WaitUtils.waitPresent(driver, locator);
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(texto);
    }
}
