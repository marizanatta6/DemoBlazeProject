package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProdutoPage {
    WebDriver driver;

    public ProdutoPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getName() {
        return driver.findElement(By.cssSelector(".name")).getText();
    }

    public String getPrice() {
        return driver.findElement(By.cssSelector(".price-container")).getText()
                     .replaceAll("[^0-9]", ""); 
    }

    public void addToCart() {
        driver.findElement(By.linkText("Add to cart")).click();
    }
}
