package Utils;

import Drivers.strategies.DriverManager;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;


import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;

public class ScreenShots implements ITestListener {
    private WebDriver driver(){
       return DriverManager.getDriver();
    }
    @Override
    public void onTestFailure(ITestResult result){
        TakesScreenshot screenshot = (TakesScreenshot) driver();
        File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
        byte[] screenshotAllure = screenshot.getScreenshotAs(OutputType.BYTES);
        try {
            FileUtils.copyFile(srcFile , new File("screenshots/" + result.getName() + ".png"));
        }catch (IOException e){
           throw new RuntimeException(e);
        }
        Allure.addAttachment("Failed Screenshot" , new ByteArrayInputStream(screenshotAllure));
    }

    public void takeScreenshot(String name){
        TakesScreenshot screenshot = (TakesScreenshot) driver();
        File srcFile = screenshot.getScreenshotAs(OutputType.FILE);

        try {
        FileUtils.copyFile(srcFile , new File("screenshots/" + name + ".png"));
        }catch (IOException e){
            throw new RuntimeException(e);
        }
    }

}
