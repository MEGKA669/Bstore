package Pages;

import Utils.Constantes;
import Utils.UIUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CardPage {
    private WebDriver driver;

    public CardPage(WebDriver driver){
        this.driver = driver;
    }

    private By bstoreCommandeVerification = By.xpath("//div[contains(@class,'ExpandableText')]//div[normalize-space()='Commande Bstore']");

    private By mailCardField = By.xpath("//div[contains(@class,'CheckoutInputContainer')]//input[@placeholder='email@exemple.com']");
    private By cardNumberField = By.xpath("//div[contains(@class,'CheckoutInputContainer')]//input[@placeholder='1234 1234 1234 1234']");
    private By dateExpCardField = By.xpath("//div[contains(@class,'CheckoutInputContainer')]//input[@placeholder='MM / AA']");
    private By cvcCardField = By.xpath("//div[contains(@class,'CheckoutInputContainer')]//input[@placeholder='CVC']");
    private By fullNameCardField = By.xpath("//div[contains(@class,'CheckoutInputContainer')]//input[@placeholder='Nom complet']");
    private By billingCountryField = By.id("billingCountry");

    private By submitButtonField = By.xpath("//div[contains(@class,'ConfirmPaymentButton')]//button[@Type='submit']");
    private By verificationOrderStatus = By.xpath("//div[contains(@class,'success-header')]//h1[normalize-space()='Merci pour votre commande !']");

    private By modalOverlay = By.cssSelector(".ModalOverlay.VerificationModal-modalOverlay");
    private By submitButtonStandard = By.xpath("//button[@data-testid='hosted-payment-submit-button']");
    private By payWithoutLink = By.xpath("//span[contains(@class,'LinkActionButton-text')]//span[normalize-space()='Payer sans Link']");


    public boolean verificationCardPageIsDisplayed(){
        WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(bstoreCommandeVerification)).isDisplayed();
            return true;
        }catch(TimeoutException e ){
            return false;
        }
    }

    public void enterCardInformationStandard(String cardNumber , String dateExpCard , String cvcCard , String fullNameCard){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        wait.until(ExpectedConditions.visibilityOfElementLocated(cardNumberField));
        driver.findElement(cardNumberField).sendKeys(cardNumber);

        wait.until(ExpectedConditions.visibilityOfElementLocated(dateExpCardField));
        driver.findElement(dateExpCardField).sendKeys(dateExpCard);

        wait.until(ExpectedConditions.visibilityOfElementLocated(cvcCardField));
        driver.findElement(cvcCardField).sendKeys(cvcCard);

        wait.until(ExpectedConditions.visibilityOfElementLocated(fullNameCardField));
        driver.findElement(fullNameCardField).sendKeys(fullNameCard);

        Select selectCountry = new Select(driver.findElement(billingCountryField));
        selectCountry.selectByValue(Constantes.COUNTRY_VALUE);
    }
    public void enterLinkEmail(String email) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));

        wait.until(ExpectedConditions.visibilityOfElementLocated(mailCardField)).sendKeys(email);
    }
    public enum PayementType{
        LINK,
        STANDARD
    }
    public void choixStandardPayement(){
        List<WebElement> iframes = driver.findElements(By.tagName("iframe"));
        System.out.println("Nombre d'iframe  : " + iframes.size());
        for(int i = 0 ; i < iframes.size(); i++ ){
            System.out.println(i + " -> " + iframes.get(i).getAttribute("name") +
                    " / " + iframes.get(i).getAttribute("class") +
                    " / " + iframes.get(i).getAttribute("id")
            );
        }
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        wait.until(ExpectedConditions.visibilityOfElementLocated(modalOverlay));
        for (int i = 0; i < 6; i++) {
            By otpInput = By.cssSelector("input[data-testid='sms-code-input-" + i + "']");
            wait.until(ExpectedConditions.elementToBeClickable(otpInput)).sendKeys("0");
        }
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modalOverlay));
        UIUtils.clickElement(driver,payWithoutLink,15);
    }
    public void clickSubmitButtonStandard(){
        UIUtils.clickElement(driver,submitButtonStandard , 15);
    }



    public void clickSubmitButtonLink(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        wait.until(ExpectedConditions.visibilityOfElementLocated(modalOverlay));
        for (int i = 0; i < 6; i++) {
            By otpInput = By.cssSelector("input[data-testid='sms-code-input-" + i + "']");
            wait.until(ExpectedConditions.elementToBeClickable(otpInput)).sendKeys("0");
        }
        wait.until(ExpectedConditions.invisibilityOfElementLocated(modalOverlay));
        UIUtils.clickElement(driver , submitButtonField , Constantes.IMPLICITTIMEOUT);
    }

    public void pay(PayementType type){
        switch (type){
            case LINK:
                clickSubmitButtonLink();
                break;
            case STANDARD:
                choixStandardPayement();
                break;
        }
    }
    public boolean validationStatusCommand(){
        WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));

        try {
        wait.until(ExpectedConditions.visibilityOfElementLocated(verificationOrderStatus)).isDisplayed();
        return true;
    }catch (TimeoutException e ){
        return false;
    }
    }


}
