package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

public class UIUtils {
    public static void clickElement(WebDriver driver , By locator , int timeOutSecond){
        WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(timeOutSecond));
        WebElement element = findElementInAllIframes(driver , locator , 15);
        if (element == null )
            throw new NoSuchElementException("Element non trouvé: " + locator);
        wait.until(ExpectedConditions.elementToBeClickable(element));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);",element);
        try {
            element.click();
        }catch (Exception e ){
            ((JavascriptExecutor)driver).executeScript("arguments[0].click();",element);
        }
        driver.switchTo().defaultContent();
    }

    public static WebElement findElementInAllIframes(WebDriver driver , By locator , int timeOutSecond){
        driver.switchTo().defaultContent();
        WebDriverWait wait = new WebDriverWait(driver , Duration.ofSeconds(timeOutSecond));
        return searchFramesRecursively(driver , locator , wait);
    }
    public static WebElement searchFramesRecursively(WebDriver driver , By locator , WebDriverWait wait){
        //1.essayer dans le DOM actuel
        try {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
        }catch (Exception ignored){}
        //2.essayer dans les iframes enfants
        List<WebElement> frames = driver.findElements(By.tagName("iframe"));
        for (int i = 0 ; i < frames.size() ; i++){
            try{
                driver.switchTo().frame(i);
                WebElement element = searchFramesRecursively(driver , locator , wait);
                if (element != null)
                    return element;
                }catch (Exception ignored){}
            finally {
                driver.switchTo().parentFrame();
            }
            }
        return null;
        }


}
