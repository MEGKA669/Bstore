import Drivers.strategies.DriverManager;
import Utils.Constantes;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.apache.log4j.Logger;
@Listeners(Utils.ScreenShots.class)
    public class HomeTest extends BaseTest {

private static final Logger logger = Logger.getLogger(HomeTest.class);
//TEST SMOKE il test qu'une seule chose : le navigateur s'ouvre et le bouton loginIfNeeded accessible
    @Test
        public void loginPage(){
        DriverManager.getDriver().get(Constantes.URL);
//        driver.get(Constantes.URL);
        homePage.clickToLogin();
        Assert.assertTrue(homePage.getLogtoTitle(),"probleme lors de l'affichage de la page de connexion");
    }

    }
