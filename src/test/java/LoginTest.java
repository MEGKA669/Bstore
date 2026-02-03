import Utils.Constantes;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {


@BeforeMethod
public void navigateToLogin(){
    driver.get(Constantes.URL);
    homePage.clickToLogin();
}
@Test(description = "Vérifie que l'utilisateur peut se connecter avec succès")
    public void loginCheck(){

    loginPage.loginAccount(frameworkPropertiesLoad.getResultat(Constantes.EMAIL),frameworkPropertiesLoad.getResultat(Constantes.PASSWORD));
    loginPage.clickConnexionButton();
    Assert.assertTrue(loginPage.verificationLogin(),"L'utilisateur n'a pas pu se connecter.");
}

}
