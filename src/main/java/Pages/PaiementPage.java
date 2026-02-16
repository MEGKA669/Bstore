package Pages;

import Drivers.strategies.DriverManager;
import Utils.Constantes;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaiementPage {

    private WebDriver driver(){
        return DriverManager.getDriver();
    };

    private By pagePaiementIsDisplayed = By.xpath("//div[contains(@class,'form-section')]//h2[normalize-space(text())='Informations de Livraison']");

    private By nameField = By.xpath("//div[contains(@class,'mantine-Input-wrapper')]//input[@name='shippingAddress.fullName']");
    private By addressField = By.xpath("//div[contains(@class,'mantine-Input-wrapper')]//input[@name='shippingAddress.street']");
    private By cityField = By.xpath("//div[contains(@class,'mantine-Group-root')]//input[@name='shippingAddress.city']");
    private By postalCodeField = By.xpath("//div[contains(@class,'mantine-Group-root')]//input[@name='shippingAddress.postalCode']");
    private By countryField = By.xpath("//div[contains(@class,'mantine-Input-wrapper')]//input[@name='shippingAddress.country']");

    private By totalPrice = By.xpath("//div[contains(@class,'price-row') and contains(@class,'total')]//p[last()]");

    private By totalPriceButton = By.xpath("//button[contains(@class,'checkout-btn')]//span[contains(normalize-space(.),'Payer')]");



    public boolean checkPagePaiementIsDisplayed(){
        WebDriverWait wait = new WebDriverWait(driver() , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(pagePaiementIsDisplayed)).isDisplayed();
            return true ;
        } catch (TimeoutException e) {
            return false;
        }
    }


    public void enterInformation(String fullname , String address , String city , String postalCode , String country){
        WebDriverWait wait = new WebDriverWait(driver() , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));

        wait.until(ExpectedConditions.visibilityOfElementLocated(nameField)).clear();
        driver().findElement(nameField).sendKeys(fullname);

        wait.until(ExpectedConditions.presenceOfElementLocated(addressField)).clear();
        driver().findElement(addressField).sendKeys(address);

        wait.until(ExpectedConditions.presenceOfElementLocated(cityField)).clear();
        driver().findElement(cityField).sendKeys(city);

        wait.until(ExpectedConditions.presenceOfElementLocated(postalCodeField)).clear();
        driver().findElement(postalCodeField).sendKeys(postalCode);

        wait.until(ExpectedConditions.presenceOfElementLocated(countryField)).clear();
        driver().findElement(countryField).sendKeys(country);
    }

    public void selectShippingMethod(String method){
        WebDriverWait wait = new WebDriverWait(driver(), Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        WebElement radioLabel = driver().findElement(By.xpath("//input[@name='shippingMethod' and @value='" + method + "']/parent::label"));
        ((JavascriptExecutor)driver()).executeScript("arguments[0].scrollIntoView();",radioLabel);
        wait.until(ExpectedConditions.elementToBeClickable(radioLabel));
        radioLabel.click();
    }

    public void selectPaymentMethod(String paymentMethode){
        WebDriverWait wait = new WebDriverWait(driver(),Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        WebElement paymentchoices = driver().findElement(By.xpath("//div[contains(@class,'payment-card')]//span[normalize-space(text())='" + paymentMethode + "']"));
        wait.until(ExpectedConditions.elementToBeClickable(paymentchoices));
        paymentchoices.click();
    }

    private double extractPrice(String text){
        return Double.parseDouble(text.replaceAll("[^0-9.,]", "").replace(",","."));
    }
    public boolean verificationPrice(){
        WebDriverWait wait = new WebDriverWait(driver(), Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(totalPrice));
            wait.until(ExpectedConditions.visibilityOfElementLocated(totalPriceButton));
            String panierText = driver().findElement(totalPrice).getText();
            String buttonText = driver().findElement(totalPriceButton).getText();
            double panier = extractPrice(panierText);
            double bouton = extractPrice(buttonText);
           return panier == bouton;
        }catch (TimeoutException e){
            return false;
        }
    }


    public void pressTotalButton(){
        WebDriverWait wait = new WebDriverWait(driver() , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        wait.until(ExpectedConditions.elementToBeClickable(totalPriceButton)).click();
    }




}
