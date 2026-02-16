package Pages;

import Drivers.strategies.DriverManager;
import Utils.Constantes;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    private WebDriver driver(){
        return DriverManager.getDriver();
    };


    private By goToPanier = By.cssSelector("#root > header > div.header-first-section > div.options-section.item > div > div:nth-child(3) > svg");
    private By verificationPanierIsDisplayed = By.xpath("//header[contains(@class,'mantine-Drawer-header')]//h2[normalize-space(text())='Menu']");
    private By checkoutButton = By.xpath("//button[contains(@class,'mantine-Button-root')]//span[normalize-space(text())='Checkout']");




    public void displayPanier(){
        WebDriverWait wait = new WebDriverWait(driver(), Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        wait.until(ExpectedConditions.presenceOfElementLocated(goToPanier));
        wait.until(ExpectedConditions.elementToBeClickable(goToPanier)).click();
    }
    public boolean verificationMenuIsDisplayed(){
        try {
            WebDriverWait wait = new WebDriverWait(driver(), Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
            wait.until(ExpectedConditions.visibilityOfElementLocated(verificationPanierIsDisplayed)).isDisplayed();
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void clickCheckButton(){
        WebDriverWait wait = new WebDriverWait(driver() , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        wait.until(ExpectedConditions.elementToBeClickable(checkoutButton)).click();
    }
}
