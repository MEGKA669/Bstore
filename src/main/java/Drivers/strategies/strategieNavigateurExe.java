package Drivers.strategies;

import Utils.Constantes;
import org.openqa.selenium.WebDriver;

public class strategieNavigateurExe{
    public static strategieNavigateurs choixNavigateur(String navigateur){
        switch (navigateur){
            case Constantes.CHROME:
                return new Chrome();
            case Constantes.FIREFOX:
                return new Firefox();
            default:
                return null;
        }
    }


}
