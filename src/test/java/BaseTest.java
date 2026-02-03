import Drivers.driverSingleton;
import Pages.*;
import Utils.Constantes;
import Utils.FrameworkPropertiesLoad;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;


public class BaseTest {
    protected WebDriver driver;
    protected HomePage homePage;
    protected LoginPage loginPage;
    protected ShopPage shopPage;
    protected CheckoutPage checkoutPage;
    protected PaiementPage paiementPage;
    protected CardPage cardPage;
    protected FrameworkPropertiesLoad frameworkPropertiesLoad;

@BeforeClass
public void setUp(){
    frameworkPropertiesLoad = new FrameworkPropertiesLoad();
    driverSingleton.getInstance(frameworkPropertiesLoad.getResultat(Constantes.NAVIGATEUR));
    driver= driverSingleton.getDriver();
    //initialiser les pages avec driver
    homePage = new HomePage(driver);
    loginPage = new LoginPage(driver);
    shopPage = new ShopPage(driver);
    checkoutPage = new CheckoutPage(driver);
    paiementPage = new PaiementPage(driver);
    cardPage = new CardPage(driver);
    }

    public void loginIfNeeded() {
        driver.get(Constantes.URL);
        if(!homePage.isUserLoggedIn()){
            homePage.clickToLogin();
            loginPage.loginAccount(frameworkPropertiesLoad.getResultat(Constantes.EMAIL),
                    frameworkPropertiesLoad.getResultat(Constantes.PASSWORD));
            loginPage.clickConnexionButton();
        }
    }
    @AfterSuite
    public void tearDown(){
    if(driver != null){
        driver.quit();
    }
    }

}
