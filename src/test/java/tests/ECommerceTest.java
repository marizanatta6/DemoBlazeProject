package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

import pages.CarrinhoPage;
import pages.HomePage;
import pages.ProdutoPage;

public class ECommerceTest {

    WebDriver driver;
    WebDriverWait wait;
    HomePage homePage;
    ProdutoPage productPage;
    CarrinhoPage cartPage;

   @BeforeEach
    public void setup() {
    WebDriverManager.chromedriver().setup();
    driver = new ChromeDriver();
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    driver.get("https://www.demoblaze.com/");
    homePage = new HomePage(driver);
    productPage = new ProdutoPage(driver);
    cartPage = new CarrinhoPage(driver);
}

    @AfterEach
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // Método auxiliar para registrar defeito
    public void logDefect(String testName, String message) {
    try {
        // gera timestamp
        String timestamp = LocalDateTime.now()
            .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

        // cria pasta de defeitos
        File defectDir = new File("defects");
        defectDir.mkdirs();

        // screenshot
        File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File destFile = new File(defectDir, testName + "_" + timestamp + ".png");
        scrFile.renameTo(destFile);

        // log em CSV
        FileWriter writer = new FileWriter(new File(defectDir, "defects.csv"), true);
        writer.append(testName).append(",")
              .append(message.replace(",", ";")).append(",")
              .append(destFile.getAbsolutePath()).append("\n");
        writer.flush();
        writer.close();
    } catch (IOException e) {
        e.printStackTrace();
    }
}

 public void registrarDefeitoExploratorio(String titulo, String descricao) {
        logDefect(titulo, descricao);
        System.out.println("Defeito registrado: " + titulo + " - " + descricao);
    }

    // -------------------- CASOS DE TESTE --------------------

    @ParameterizedTest
    @CsvFileSource(resources = "/csv/produtos.csv", numLinesToSkip = 1)
    public void testAddProductToCart(String productName) {
        try {
            homePage.selectProduct(productName);

            String nameOnProduct = productPage.getName();
            String priceOnProduct = productPage.getPrice();

            assertEquals(productName, nameOnProduct, "Nome do produto na página está incorreto.");

            productPage.addToCart();
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();

            driver.findElement(By.linkText("Cart")).click();
            String nameOnCart = cartPage.getCartName();
            String priceOnCart = cartPage.getCartPrice();
            assertEquals(productName, nameOnCart, "Nome do produto no carrinho está incorreto.");
            assertEquals(priceOnProduct, priceOnCart, "Preço do produto no carrinho está incorreto.");

        } catch (AssertionError | Exception e) {
            logDefect("testAddProductToCart", e.getMessage());
            throw e; // relança para o JUnit marcar como falha
        }
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/csv/produtos.csv", numLinesToSkip = 1)
    public void testPriceValidation(String productName) {
        try {
            homePage.selectProduct(productName);

            String priceOnProduct = productPage.getPrice();

            productPage.addToCart();
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            driver.findElement(By.linkText("Cart")).click();

            String priceOnCart = cartPage.getCartPrice();
            assertEquals(priceOnProduct, priceOnCart, "Preço do produto no carrinho não bate com a página do produto.");

        } catch (AssertionError | Exception e) {
            logDefect("testPriceValidation", e.getMessage());
            throw e;
        }
    }

    @ParameterizedTest
    @CsvFileSource(resources = "/csv/categorias.csv", numLinesToSkip = 1)
    public void testCategoryNavigation(String category, String productName) {
        try {
            driver.findElement(By.linkText(category)).click();
            homePage.selectProduct(productName);

            String nameOnProduct = productPage.getName();
            assertEquals(productName, nameOnProduct, "Produto selecionado não corresponde ao esperado na categoria.");

        } catch (AssertionError | Exception e) {
            logDefect("testCategoryNavigation", e.getMessage());
            throw e;
        }
    }
}
