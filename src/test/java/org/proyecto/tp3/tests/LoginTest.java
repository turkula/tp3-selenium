package org.proyecto.tp3.tests;
import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;
public class LoginTest {

    WebDriver driver;

    @BeforeEach
    void setUp() {
        System.setProperty("webdriver.gecko.driver", "C:\\drivers\\geckodriver.exe"); // ruta a su geckodriver
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test
    void testLoginExitoso() {
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // Verifica que el usuario llegó a la página de inventario
        assertTrue(driver.getCurrentUrl().contains("inventory.html"));
    }

    @AfterEach
    void tearDown() {
        driver.quit();
    }
}
