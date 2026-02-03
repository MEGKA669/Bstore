package Drivers;

import Drivers.strategies.strategieNavigateurExe;
import Drivers.strategies.strategieNavigateurs;
import Utils.Constantes;
import org.openqa.selenium.WebDriver;

import java.sql.Struct;
import java.time.Duration;

public class driverSingleton {

    private static WebDriver driver;
    private static driverSingleton instance = null;


    private driverSingleton(String driver){
        Instancier(driver);
    }


    private WebDriver Instancier(String strategie){
        strategieNavigateurs strategieNavigateurs = strategieNavigateurExe.choixNavigateur(strategie);
        driver = strategieNavigateurs.setNavigateur();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Constantes.IMPLICITTIMEOUT));
        driver.manage().window().maximize();
        return driver;
    }

    public static driverSingleton getInstance(String driver){
        if (instance == null){
            instance = new driverSingleton(driver);
        }
        return instance;
    }

    public static WebDriver getDriver(){
        return driver;
    }






    public void closeObject(){
        instance = null;
        driver.quit();
    }

}
