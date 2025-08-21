package tests;

import pages.LoginPage;
import org.testng.Assert;
import pages.CartPage;
import pages.ProductsPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginPageUI() throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);

        // Verify login button is present
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login button should be visible");

        // Perform login steps
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        System.out.println(driver.getTitle());

        Thread.sleep(5000); // Wait for the page to load
        // Example assertion (update as per your app)
        Assert.assertTrue(driver.getTitle().contains("Swag Labs"), "Login failed!");
    }

    @Test
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        // Add assertions to verify successful login

        // Add Sauce Labs Bolt T-Shirt to cart using ProductsPage
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBoltTShirtToCart();

        // Use CartPage methods for cart and checkout
        CartPage cartPage = new CartPage(driver);
        cartPage.goToCart();
        cartPage.goToCheckout();
    }
}