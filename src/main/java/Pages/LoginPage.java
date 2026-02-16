package Pages;

import Drivers.strategies.DriverManager;
import Utils.Constantes;
import Utils.UIUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    private WebDriver driver(){
        return DriverManager.getDriver();
    }
//    private WebDriver driver;
//    public LoginPage(WebDriver driver){
//        this.driver = driver;
//    }

    private By usernameField = By.xpath("//input[@name='identifier' and @type='text']");
    private By passwordField = By.xpath("//input[@type='password' and @name='password']");
    private By connexionButton = By.xpath("//button[@type='submit' and @name='submit' and contains(., 'Connexion')]");

    private By loginVerification = By.cssSelector("#root > header > div.header-first-section > div.options-section.item > div > div:nth-child(1) > div");

    public void loginAccount(String username , String password){
        WebDriverWait wait = new WebDriverWait(driver() , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));

        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameField)).sendKeys(username);
        wait.until(ExpectedConditions.visibilityOfElementLocated(passwordField)).sendKeys(password);
    }
    public void clickConnexionButton(){
//        WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
//        wait.until(ExpectedConditions.elementToBeClickable(connexionButton)).click();

        UIUtils.clickElement(driver() , connexionButton , Constantes.IMPLICITTIMEOUT);
    }
    public boolean verificationLogin(){
        WebDriverWait wait = new WebDriverWait(driver() , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        wait.until(ExpectedConditions.visibilityOfElementLocated(loginVerification));
        return true;
    }
}

