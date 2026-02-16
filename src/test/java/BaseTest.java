import Drivers.strategies.DriverFactory;
import Drivers.strategies.DriverManager;
import Pages.*;
import Utils.Constantes;
import Utils.FrameworkPropertiesLoad;
import Utils.ScreenShots;
import org.apache.log4j.PropertyConfigurator;
import org.testng.annotations.*;


public class BaseTest {
    protected HomePage homePage;
    protected LoginPage loginPage;
    protected ShopPage shopPage;
    protected CheckoutPage checkoutPage;
    protected PaiementPage paiementPage;
    protected CardPage cardPage;
    protected HelperClass helperClass;
    protected FrameworkPropertiesLoad frameworkPropertiesLoad;
    protected ScreenShots screenShots;

    @BeforeSuite
    public void configureLogs() {
        PropertyConfigurator.configure("C:/Users/aitid/IdeaProjects/BstoreProject/src/main/resources/log4j.properties");
    }

    @Parameters("browser")
    @BeforeMethod
    public void setUp(@Optional("chrome") String browser) {
        DriverManager.setDriver(DriverFactory.createInstance(browser));
        DriverManager.getDriver().manage().window().maximize();
        //initialiser les pages avec driver
        homePage = new HomePage();
        loginPage = new LoginPage();
        shopPage = new ShopPage();
        checkoutPage = new CheckoutPage();
        paiementPage = new PaiementPage();
        cardPage = new CardPage();
        helperClass = new HelperClass();
        frameworkPropertiesLoad = new FrameworkPropertiesLoad();
        screenShots = new ScreenShots();
    }

    public void loginIfNeeded() {
        DriverManager.getDriver().get(frameworkPropertiesLoad.getResultat(Constantes.URL));
        if (!homePage.isUserLoggedIn()) {
            homePage.clickToLogin();
            loginPage.loginAccount(frameworkPropertiesLoad.getResultat(Constantes.EMAIL),
                    frameworkPropertiesLoad.getResultat(Constantes.PASSWORD));
            loginPage.clickConnexionButton();
        }
        shopPage.pageProductIsDisplayed();
    }

    @AfterMethod
    public void tearDown() {
        if (DriverManager.getDriver() != null) {
            DriverManager.getDriver().quit();
            DriverManager.unload();
        }
    }

}


