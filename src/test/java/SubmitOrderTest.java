import TestComponents.BaseTest;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageobjects.*;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class SubmitOrderTest extends BaseTest{

    String successfulMessage = "THANKYOU FOR THE ORDER.";

    @Test(dataProvider = "getData", groups = {"Purchase"})
    public void submitOrder(HashMap<String, String> data) throws InterruptedException, IOException {
        String email = data.get("email");
        String password = data.get("password");
        String productName = data.get("productName");

        ProductCatalogue productCatalogue = landingPage.loginApplication(email, password);

        List<WebElement> products = productCatalogue.getProductList();
        productCatalogue.addProductToCart(productName);
        CartPage cartPage = productCatalogue.goToCartPage();
        Boolean match = cartPage.verifyIsProductDisplay(productName);
        Assert.assertTrue(match);
        CheckoutPage checkoutPage = cartPage.goToCheckout();
        checkoutPage.selectCountry();
        ConfirmationPage confirmationPage = checkoutPage.submitOrder();
        String confirmMessage = confirmationPage.verifyConfirmationMessage();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase(successfulMessage));

    }

    // Verify ZARA COAT 3 is displaying in orders page
    @Test(dependsOnMethods = "submitOrder")
    public void orderHistoryTest() {
        String productName = "ZARA COAT 3";
        String email = "testtoan@email.com";
        String password = "Test123@";

        // ZARA COAT 3
        ProductCatalogue productCatalogue = landingPage.loginApplication(email, password);
        OrderPage orderPage = productCatalogue.goToOrderPage();
        Assert.assertTrue(orderPage.verifyOrderDisplay(productName));

    }

    @DataProvider
    public Object[][] getData() throws IOException {
        String filePathJson = "/src/test/java/data/PurchaseOrder.json";
        List<HashMap<String, String>> data = mapDataToHashMap(filePathJson);
        return new Object[][] {{data.get(0)}, {data.get(1)}};
    }

}
