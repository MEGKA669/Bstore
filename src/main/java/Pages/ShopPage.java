package Pages;

import Drivers.strategies.DriverManager;
import Utils.Constantes;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import Utils.UIUtils;
import java.time.Duration;

public class ShopPage {

    private WebDriver driver(){
        return DriverManager.getDriver();
    };


    private By productField = By.cssSelector("#root > div.container > div > div.m_a2dae653.mantine-Carousel-viewport > div > div:nth-child(2) > div > div:nth-child(1) > div.m_71ac47fc.mantine-AspectRatio-root");
    private By verificationProductPage = By.cssSelector("#root > div > div.product-details-container > p.mantine-focus-auto.product-price.m_b6d8b162.mantine-Text-root");
    private By sizeDropdown = By.xpath("//input[@placeholder='Sélectionner une variante']");
    private By addProductToPanier = By.cssSelector("#root > div > div.product-details-container > div.purchase-btn-container > button.mantine-focus-auto.mantine-active.m_77c9d27d.mantine-Button-root.m_87cf2631.mantine-UnstyledButton-root > span > span");
    private By verificationProductAdded = By.cssSelector("#root > header > div.header-first-section > div.options-section.item > div > div:nth-child(3) > div");

    public void choiceProduct(){
//        WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
//        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();",driver.findElement(productField));
//        wait.until(ExpectedConditions.elementToBeClickable(productField)).click();
        UIUtils.clickElement(driver() , productField , Constantes.IMPLICITTIMEOUT);
    }

    public boolean pageProductIsDisplayed(){
        WebDriverWait wait = new WebDriverWait(driver() , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(verificationProductPage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void choiceSize(String taille){
        WebDriverWait wait = new WebDriverWait(driver() , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
//        wait.until(ExpectedConditions.elementToBeClickable(sizeDropdown)).click();
        UIUtils.clickElement(driver() , sizeDropdown , Constantes.IMPLICITTIMEOUT);
        By tailleOption = By.xpath("//div[@role='option']//span[normalize-space(text())='" + taille + "']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(tailleOption));
        UIUtils.clickElement(driver() , tailleOption , Constantes.IMPLICITTIMEOUT);
        //wait.until(ExpectedConditions.elementToBeClickable(tailleOption)).click();
         }

    public void addProduct(){
//        WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(addProductToPanier)).click();
        UIUtils.clickElement(driver() , addProductToPanier , Constantes.IMPLICITTIMEOUT);
    }

    public boolean verificationProductAddSucc(){
        WebDriverWait wait = new WebDriverWait(driver() , Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        try{
            wait.until(ExpectedConditions.visibilityOfElementLocated(verificationProductAdded));
            return true;
        }catch (Exception e){
            return false;
        }
    }

}
