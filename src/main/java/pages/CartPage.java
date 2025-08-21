package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage extends BasePage {
    private By boltTShirtCartItem = By.xpath("//div[@class='cart_item']//div[text()='Sauce Labs Bolt T-Shirt']");
    private By cartIcon = By.className("shopping_cart_link");
    // Updated locator for checkout button as <a> tag with text 'Checkout'
    private By checkoutButton = By.xpath("//a[contains(text(),'CHECKOUT')]");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void goToCart() {
        driver.findElement(cartIcon).click();
    }

    public void goToCheckout() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Wait for the cart item to appear
        wait.until(ExpectedConditions.visibilityOfElementLocated(boltTShirtCartItem));
        // Then wait for the checkout button to be clickable
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }
}
