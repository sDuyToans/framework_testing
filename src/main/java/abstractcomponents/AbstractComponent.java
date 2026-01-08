package abstractcomponents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pageobjects.CartPage;
import pageobjects.OrderPage;

import java.time.Duration;

public class AbstractComponent {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//button[@routerlink='/dashboard/cart']")
    private WebElement cartHeader;

    @FindBy(xpath = "//button[@routerlink='/dashboard/myorders']")
    private WebElement orderHeader;

    public AbstractComponent(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(this.driver, Duration.ofSeconds(5));
    }

    public CartPage goToCartPage(){
        cartHeader.click();
        CartPage cartPage = new CartPage(driver);
        return cartPage;
    }

    public OrderPage goToOrderPage(){
        orderHeader.click();
        OrderPage orderPage = new OrderPage(this.driver);
        return orderPage;
    }

    public void waitForElementToAppear(By findBy){
        wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
    }

    public void waitForElementToAppear(WebElement element){
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForElementToDisappear(WebElement webElement) throws InterruptedException {
//        wait.until(ExpectedConditions.invisibilityOf(webElement)); -> hidden spinner make it slow down -> sol use thread
        Thread.sleep(1000);
    }
}
