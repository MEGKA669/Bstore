import Utils.Constantes;
import org.testng.annotations.Test;
import org.testng.Assert;


    public class HomeTest extends BaseTest {

//TEST SMOKE il test qu'une seule chose : le navigateur s'ouvre et le bouton loginIfNeeded accessible
    @Test
        public void loginPage(){
        driver.get(Constantes.URL);
        homePage.clickToLogin();
        Assert.assertTrue(homePage.getLogtoTitle(),"probleme lors de l'affichage de la page de connexion");
    }

    }
