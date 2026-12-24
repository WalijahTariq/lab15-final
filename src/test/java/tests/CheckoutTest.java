package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.*;

public class CheckoutTest extends BaseTest {

    @Test
    @DisplayName("TC-05 Checkout with valid details shows the thank-you message")
    void checkoutWithValidDetails() {
        new LoginPage(driver).loginAs(System.getProperty("app.user", "standard_user"), "secret_sauce");
        InventoryPage inventory = new InventoryPage(driver);
        inventory.addToCart("sauce-labs-backpack");
        inventory.openCart();

        CheckoutPage checkout = new CheckoutPage(driver);
        checkout.clickCheckout();
        checkout.enterDetails("Test", "User", "44000");   // test data only
        checkout.clickContinue();
        checkout.clickFinish();

        assertEquals("Thank you for your order!", checkout.getConfirmationText());
    }
}
