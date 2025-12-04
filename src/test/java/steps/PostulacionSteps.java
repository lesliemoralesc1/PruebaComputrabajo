package steps;

import com.github.javafaker.Faker;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import pages.FomularioRegistroPage;
import pages.HomePage;
import pages.Loginpage;
import pages.PaisesPage;
import pages.ResultadosPage;

public class PostulacionSteps {
    private final WebDriver driver;
    private final HomePage homePage;
    private final PaisesPage paisesPage;
    private final ResultadosPage resultadosPage;
    private final GestionOfertasSteps gestionOfertasSteps;
    private final Loginpage loginpage;
    private final FomularioRegistroPage fomularioRegistroPage;

    private Faker faker;

    //Datos de prueba
    private String nombre;
    private String apellido;
    private String email;
    private String password;

    public PostulacionSteps(World world, HomePage homePage, PaisesPage paisesPage, ResultadosPage resultadosPage, GestionOfertasSteps gestionOfertasSteps, Loginpage loginpage, FomularioRegistroPage fomularioRegistroPage) {
        driver = world.driver;
        this.homePage = homePage;
        this.paisesPage = paisesPage;
        this.resultadosPage = resultadosPage;
        this.loginpage = loginpage;
        this.fomularioRegistroPage = fomularioRegistroPage;
        this.faker = new Faker();
        this.gestionOfertasSteps = gestionOfertasSteps;
    }

    @Given("los datos iniciales:")
    public void cargarDatosIniciales(io.cucumber.datatable.DataTable dataTable) {
        var datos = dataTable.asMaps(String.class, String.class).get(0);

        gestionOfertasSteps.setLugar(datos.get("lugar"));
        gestionOfertasSteps.setCargo(datos.get("cargo"));
        gestionOfertasSteps.setSalario(datos.get("salario"));
        gestionOfertasSteps.setExperiencia(datos.get("experiencia"));
        gestionOfertasSteps.setOferta(datos.get("oferta"));
    }

    @Given("ha localizado la oferta {string} en {string}")
    public void haLocalizadoLaOfertaEn(String cargo, String lugar) {
        gestionOfertasSteps.setCargo(cargo);
        gestionOfertasSteps.setLugar(lugar);

        gestionOfertasSteps.cuandoRealizaUnaBúsquedaCon(lugar, cargo);
        gestionOfertasSteps.aplicaLosFiltrosY(
                gestionOfertasSteps.getSalario(),
                gestionOfertasSteps.getExperiencia()
        );
        gestionOfertasSteps.entoncesDeberíaVisualizarLaOfertaEnLugar(gestionOfertasSteps.getOferta(), gestionOfertasSteps.getLugar());
    }

    @When("inicia la postulación a la oferta")
    public void iniciaLaPostulaciónALaOferta() {
        resultadosPage.iniciarPostulacion(gestionOfertasSteps.getOferta(), gestionOfertasSteps.getLugar());
    }

    @And("ingresa el email")
    public void ingresaElEmail() {
        email = "pruebaemail1@tester.com";
        loginpage.ingresarEmail(email);
    }

    @And("completa el formulario con datos válidos")
    public void completaElFormularioConDatosVálidos() {
        nombre = faker.name().firstName();
        apellido = faker.name().lastName();
        password = faker.internet().password(8, 16, true, true, true);
        fomularioRegistroPage.completarFormulario(nombre, apellido, password, gestionOfertasSteps.getCargo(), gestionOfertasSteps.getLugar());
    }

    @Then("se debe mostrar un error indicando {string}")
    public void seDebeMostrarUnErrorIndicando(String textoError) {
        fomularioRegistroPage.validarErrorCaptcha(textoError);
    }
}
