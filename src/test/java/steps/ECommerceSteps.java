package steps;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.pt.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.CarrinhoPage;
import pages.HomePage;
import pages.ProdutoPage;

public class ECommerceSteps {

    WebDriver driver;
    WebDriverWait wait;
    HomePage homePage;
    ProdutoPage productPage;
    CarrinhoPage cartPage;
    String priceOnProduct;

    @io.cucumber.java.Before
    public void setup() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        homePage = new HomePage(driver);
        productPage = new ProdutoPage(driver);
        cartPage = new CarrinhoPage(driver);
    }

    @io.cucumber.java.After
    public void teardown() {
        if (driver != null) driver.quit();
    }

    @Dado("que estou na página inicial")
    public void que_estou_na_pagina_inicial() {
        driver.get("https://www.demoblaze.com/");
    }

    @Quando("seleciono o produto {string}")
    public void seleciono_o_produto(String produto) {
        homePage.selectProduct(produto);
    }

    @Quando("adiciono ao carrinho")
    public void adiciono_ao_carrinho() {
        priceOnProduct = productPage.getPrice();
        productPage.addToCart();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    @Então("o produto {string} deve aparecer no carrinho")
    public void o_produto_deve_aparecer_no_carrinho(String produto) {
        driver.findElement(By.linkText("Cart")).click();
        String nameOnCart = cartPage.getCartName();
        assertEquals(produto, nameOnCart);
    }

    @Dado("que estou na página do produto {string}")
    public void que_estou_na_pagina_do_produto(String produto) {
        driver.get("https://www.demoblaze.com/");
        homePage.selectProduct(produto);
        priceOnProduct = productPage.getPrice();
    }

    @Quando("adiciono o produto ao carrinho")
    public void adiciono_o_produto_ao_carrinho() {
        productPage.addToCart();
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
        driver.findElement(By.linkText("Cart")).click();
    }

    @Então("o preço do produto no carrinho deve ser igual ao preço exibido na página do produto")
    public void o_preco_do_produto_no_carrinho_deve_ser_igual_ao_preco_exibido_na_pagina_do_produto() {
        String priceOnCart = cartPage.getCartPrice();
        assertEquals(priceOnProduct, priceOnCart);
    }

    @Quando("seleciono a categoria {string}")
    public void seleciono_a_categoria(String categoria) {
        driver.findElement(By.linkText(categoria)).click();
    }

    @Então("o produto exibido deve ser {string}")
    public void o_produto_exibido_deve_ser(String produto) {
        String nameOnProduct = productPage.getName();
        assertEquals(produto, nameOnProduct);
    }
}