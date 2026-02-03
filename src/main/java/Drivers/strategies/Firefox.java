package Drivers.strategies;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Firefox implements strategieNavigateurs{
    @Override
    public WebDriver setNavigateur() {
        WebDriver driver = new FirefoxDriver();
        return driver;
    }
}
