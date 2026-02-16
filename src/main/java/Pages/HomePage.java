package Pages;

import Drivers.strategies.DriverManager;
import Utils.Constantes;
import Utils.ConstantesSelectors;
import Utils.FrameworkPropertiesLoad;
import Utils.UIUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Properties;


public class HomePage {
    private WebDriver driver(){
        return DriverManager.getDriver();
    }
//    private WebDriver driver;
//    public HomePage(WebDriver driver){
//        this.driver = driver;
//    }

    private By loginButton = By.cssSelector("#root > header > div.header-first-section > div.options-section.item > div > svg.tabler-icon.tabler-icon-user.icon");

    private By wishList = By.cssSelector("#root > header > div.header-first-section > div.options-section.item > div > svg.tabler-icon.tabler-icon-heart.icon");

    private By  goToPanier = By.cssSelector("#root > header > div.header-first-section > div.options-section.item > div > svg.tabler-icon.tabler-icon-shopping-cart.icon");

    private By logtoRedirection = By.cssSelector("div.logto_branding-header div._9b8WI_headline");

    private By loginVerification = By.cssSelector("#root > header > div.header-first-section > div.options-section.item > div > div:nth-child(1) > div");


    public void clickToLogin(){
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
//
//        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();

        UIUtils.clickElement(driver(),loginButton,Constantes.IMPLICITTIMEOUT);
    }


    public boolean getLogtoTitle(){
        WebDriverWait wait = new WebDriverWait(driver(), Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(logtoRedirection, Constantes.LOGTOCONNEXION));
            return true;
    }
    public boolean isUserLoggedIn(){
        try {
            WebDriverWait wait = new WebDriverWait(driver() , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
            wait.until(ExpectedConditions.visibilityOfElementLocated(loginVerification));
            return true;
        }catch (Exception e){
            return false;
        }
    }
}
