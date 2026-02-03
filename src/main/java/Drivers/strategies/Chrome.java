package Drivers.strategies;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Chrome implements strategieNavigateurs{
    @Override
    public WebDriver setNavigateur() {
        //System.setProperty("webdriver.chrome.driver" , "src/main/resources/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("useAutomationExtension" , false);
        options.addArguments("--no-sandbox");
        return new ChromeDriver(options);
    }
}
