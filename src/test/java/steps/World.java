package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import utilities.Logs;

import java.time.Duration;

public class World {
    public WebDriver driver;

    @Before
    public void setUp() {
        Logs.debug("CONFIGURANDO DRIVER");

        ChromeOptions options = new ChromeOptions()
                .addArguments("--start-maximized")
                .addArguments("--remote-allow-origins=*")
                .addArguments("--disable-popup-blocking")
                .addArguments("--disable-default-apps")
                .addArguments("--disable-extensions-file-access-check")
                .addArguments("--incognito")
                .addArguments("--disable-infobars")
                .addArguments("--disable-gpu");

        if (Boolean.parseBoolean(System.getProperty("browser.headless", "false"))) {
            options.addArguments("--headless=new");
            Logs.debug("Modo headless activado");
        }

        try {
            WebDriverManager.chromedriver().clearDriverCache().setup();
            driver = new ChromeDriver(options);
        } catch (Exception e) {
            Logs.error("Error inicializando ChromeDriver: " + e.getMessage());
            throw e;
        }

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        driver.manage().timeouts().scriptTimeout(Duration.ofSeconds(10));
    }

    @After
    public void tearDown() {
        Logs.debug("CERRANDO DRIVER");
        if (driver != null) {
            driver.quit();
        }
    }
}