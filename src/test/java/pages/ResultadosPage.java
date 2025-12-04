package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import steps.World;
import utilities.AgregarTexto;
import utilities.Logs;
import utilities.WaitUtils;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class ResultadosPage {

    private final WebDriver driver;

    private final By inputCargo = By.id("prof-cat-search-input");
    private final By filtroSalario = By.xpath("//p[text()='Salario']");
    private final By filtroExperiencia = By.xpath("//p[text()='Experiencia']");
    private By ubicacionOferta;
    private String oferta;
    private String lugar;

    public ResultadosPage(World world) {
        this.driver = world.driver;
    }

    public void ingresarCargo(String cargo) {
        Logs.info("Ingresando cargo: " + cargo);
        AgregarTexto.en(driver, inputCargo, cargo);
    }

    public void aplicarFiltros(String salario, String experiencia) {

        Logs.info("Preparando selectores dinámicos");

        By selectorSalario = By.xpath(String.format("//span[contains(normalize-space(), '%s')]", salario));
        By selectorExperiencia = By.xpath(String.format("//span[contains(normalize-space(), '%s')]", experiencia));
        cerrarPopupWebPush();
        Logs.info("Aplicando filtro de experiencia: " + experiencia);
        WaitUtils.waitClickable(driver, filtroExperiencia).click();
        WaitUtils.waitClickable(driver, selectorExperiencia).click();

        Logs.info("Aplicando filtro de salario: " + salario);
        WaitUtils.waitClickable(driver, filtroSalario).click();
        WaitUtils.waitClickable(driver, selectorSalario).click();
    }

    public void validarOfertaEnLugar(String oferta, String lugar) {
        this.oferta = oferta;
        this.lugar = lugar;
        Logs.info("Validando que la oferta '" + this.oferta + "' está en la ubicación: " + this.lugar);
        ubicacionOferta = By.xpath(String.format("//article[contains(@class, 'box_offer')]//a[contains(normalize-space(), '%s')]" + "/ancestor::article//span[contains(normalize-space(), '%s')]", this.oferta, this.lugar));

        WebElement elemento = WaitUtils.waitVisible(driver, ubicacionOferta);

        String textoUbicacion = elemento.getText();
        Logs.debug("Ubicación encontrada: " + textoUbicacion);
        assertTrue(textoUbicacion.contains(lugar), String.format("La oferta '%s' NO está ubicada en '%s'. Ubicación encontrada: %s", oferta, lugar, textoUbicacion));
    }

    public void cerrarPopupWebPush() {
        try {
            By fondoPopUp = By.id("pop-up-webpush-background");
            By btnNoPermitir = By.xpath("//button[contains(@onclick,'webpush_subscribe_ko')]");

            Logs.info("Verificando si el pop-up WebPush está visible...");
            WaitUtils.waitVisible(driver, fondoPopUp);

            Logs.info("Pop-up detectado. Intentando cerrar...");
            WaitUtils.waitClickable(driver, btnNoPermitir).click();

            Logs.info("Pop-up cerrado correctamente.");
            // Esperar a que desaparezca
            WaitUtils.waitInvisible(driver, fondoPopUp, 3);

        } catch (Exception e) {
            Logs.warning("No apareció el pop-up WebPush. Continuando...");
        }
    }

    public void iniciarPostulacion(String oferta, String lugar) {
        Logs.info("Iniciando postulación a la oferta...");

        By botonOpciones = By.xpath(String.format("//article[contains(@class, 'box_offer') and .//a[contains(normalize-space(), '%s')] and .//span[contains(normalize-space(), '%s')]] //div[contains(@class,'opt_dots')]", oferta, lugar));
        By botonAplicar = By.xpath(String.format("//article[contains(@class, 'box_offer') and .//a[contains(normalize-space(), '%s')] and .//span[contains(normalize-space(), '%s')]] //span[contains(normalize-space(),'Aplicar')]", oferta, lugar));

        Logs.info("Clic en el botón de opciones de la oferta.");
        WaitUtils.waitClickable(driver, botonOpciones).click();

        Logs.info("Clic en el botón aplicar de la oferta.");
        WaitUtils.waitClickable(driver, botonAplicar).click();
    }
}



