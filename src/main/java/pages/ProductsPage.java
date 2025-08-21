package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage extends BasePage {
    // Exact working XPath for Sauce Labs Bolt T-Shirt add-to-cart button
    private By boltTShirtAddToCart = By
            .xpath("//div[text()='Sauce Labs Bolt T-Shirt']/ancestor::div[contains(@class,'inventory_item')]//button");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void addBoltTShirtToCart() {
        driver.findElement(boltTShirtAddToCart).click();
    }
}
