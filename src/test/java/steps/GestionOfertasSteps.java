package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.Getter;
import lombok.Setter;
import org.openqa.selenium.WebDriver;
import pages.HomePage;
import pages.PaisesPage;
import pages.ResultadosPage;
import utilities.Logs;

@Getter
@Setter
public class GestionOfertasSteps {
    private final WebDriver driver;
    private final HomePage homePage;
    private final PaisesPage paisesPage;
    private final ResultadosPage resultadosPage;
    private String oferta;
    private String lugar;
    private String cargo;
    private String salario;
    private String experiencia;

    public GestionOfertasSteps(World world, HomePage homePage, PaisesPage paisesPage, ResultadosPage resultadosPage) {
        driver = world.driver;
        this.homePage = homePage;
        this.paisesPage = paisesPage;
        this.resultadosPage = resultadosPage;
    }

    @Given("el usuario accede al portal {string}")
    public void elUsuarioAccedeAlPortal(String url) {
        driver.get(url);
    }

    @And("selecciona el país {string}")
    public void seleccionaElPaís(String pais) {
        Logs.info("Seleccionando el país: " + pais);
        paisesPage.seleccionarPais(pais);
    }

    @Then("valida que la pagina es {string}")
    public void validaQueLaPaginaEs(String urlEsperada) {
        Logs.info("Validando URL esperada: " + urlEsperada);
        homePage.validarPagina(urlEsperada);
    }

    @When("Cuando realiza una búsqueda con {string} y {string}")
    public void cuandoRealizaUnaBúsquedaCon(String lugar, String cargo) {
        Logs.info("Realizando búsqueda con lugar: " + lugar);
        homePage.buscarPorUbicacion(lugar);

        Logs.info("Ingresando cargo: " + cargo);
        this.cargo = cargo;
        resultadosPage.ingresarCargo(cargo);
    }

    @And("aplica los filtros {string} y {string}")
    public void aplicaLosFiltrosY(String salario, String experiencia) {
        this.salario = salario;
        this.experiencia = experiencia;
        resultadosPage.aplicarFiltros(salario, experiencia);
    }

    @Then("Entonces debería visualizar la oferta {string} en {string}")
    public void entoncesDeberíaVisualizarLaOfertaEnLugar(String oferta, String lugar) {
        this.oferta = oferta;
        this.lugar = lugar;
        Logs.info("Validando oferta: " + oferta + " en lugar: " + lugar);
        resultadosPage.validarOfertaEnLugar(oferta, lugar);
    }


}
