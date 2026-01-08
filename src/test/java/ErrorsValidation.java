import TestComponents.BaseTest;
import TestComponents.RetryTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageobjects.CartPage;
import pageobjects.CheckoutPage;
import pageobjects.ConfirmationPage;
import pageobjects.ProductCatalogue;

import java.io.IOException;
import java.util.List;

public class ErrorsValidation extends BaseTest {

    @Test(groups = "ErrorHandling", retryAnalyzer = RetryTest.class)
    public void submitOrder() {
        // wrong email and password
        String email = "testasdtoan@email.com";
        String password = "Test123@asd";

        ProductCatalogue productCatalogue = landingPage.loginApplication(email, password);
        Assert.assertEquals(
                landingPage.getErrorMessage(),
                "Incorrect email or password."
        );

    }

    @Test
    public void ProductErrorValidation() throws InterruptedException, IOException {
        String productNameCheck = "ZARA COAT 3333";
        String productNameAdd = "ZARA COAT 3";
        String email = "testtoan@email.com";
        String password = "Test123@";
        String successfulMessage = "THANKYOU FOR THE ORDER.";

        ProductCatalogue productCatalogue = landingPage.loginApplication(email, password);

        List<WebElement> products = productCatalogue.getProductList();
        productCatalogue.addProductToCart(productNameAdd);
        CartPage cartPage = productCatalogue.goToCartPage();
        Boolean match = cartPage.verifyIsProductDisplay(productNameCheck);
        Assert.assertTrue(match);

    }
}
