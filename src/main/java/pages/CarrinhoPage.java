package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CarrinhoPage {
    WebDriver driver;

    public CarrinhoPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getCartName() {
        return driver.findElement(By.xpath("//tr/td[2]")).getText(); 
    }

    public String getCartPrice() {
        return driver.findElement(By.xpath("//tr/td[3]")).getText(); 
    }
}
