import Drivers.strategies.DriverManager;
import Utils.Constantes;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.testng.Assert;
import org.testng.annotations.*;
import Utils.ScreenShots;


@Listeners(Utils.ScreenShots.class)
public class LoginTest extends BaseTest {

    private static final Logger logger = Logger.getLogger(LoginTest.class);

@BeforeMethod
public void navigateToLogin(){
    Allure.step("navigation vers la page du site Bstore");
    DriverManager.getDriver().get(frameworkPropertiesLoad.getResultat(Constantes.URL));
    Allure.step("navigation vers la page de connexion du site Bstore");
    homePage.clickToLogin();

}
@Description("Vérifie que l'utilisateur peut se connecter avec succès")
@Test(description = "Vérifie que l'utilisateur peut se connecter avec succès")
    public void loginCheck(){
    logger.info("Remplir les informations de l'utilisateur pour la connexion");
    Allure.step("Remplir les informations de connexion de l'utilisateur");
    logger.warn("Le bouton de connexion n'a pas été trouvé, tentative alternative");
    try {
        loginPage.loginAccount(frameworkPropertiesLoad.getResultat(Constantes.EMAIL), frameworkPropertiesLoad.getResultat(Constantes.PASSWORD));
        loginPage.clickConnexionButton();
        logger.error("Échec : l'utilisateur n'a pas pu se connecter !");
        Allure.step("Validation de la connexion de l'utilisateur");
        Assert.assertTrue(loginPage.verificationLogin(), "L'utilisateur n'a pas pu se connecter.");
        logger.info("Connexion validée, utilisateur connecté");
    }catch (Exception e ){
        logger.error("Connexion échouée : " + e.getMessage());
        throw e ;
    }
}


//@Test(dataProvider = "bstoreData" , dataProviderClass = LoginDataProvider.class)
public void loginMultiUsrs(String email , String password){
        loginPage.loginAccount(email , password);
        loginPage.clickConnexionButton();
        Assert.assertTrue(loginPage.verificationLogin(),"L'utilisateur n'a pas pu se connecter.");

}

}
