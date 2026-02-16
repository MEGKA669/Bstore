package Drivers.strategies;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class DriverFactory {
    public static WebDriver createInstance(String browser){
        if (browser == null){
            browser = "chrome";
        }
        switch (browser.toLowerCase()){
            case "chrome" :
                ChromeOptions options = new ChromeOptions();
                options.setExperimentalOption("useAutomationExtension" , false);
                options.addArguments("--no-sandbox");
                return new ChromeDriver(options);

            case "firefox" :
                return new FirefoxDriver();
            case "remote-chrome" :
                ChromeOptions options1 = new ChromeOptions();
                try {
                    return new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), options1);
                }catch (MalformedURLException e){
                    throw new RuntimeException(e);
                }
            default:
                throw new IllegalArgumentException("navigateur non supporté : " + browser);
        }
    }
}
