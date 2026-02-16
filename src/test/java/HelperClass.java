import Drivers.strategies.DriverManager;
import Pages.CheckoutPage;
import Pages.PaiementPage;
import Utils.Constantes;
import Utils.FrameworkPropertiesLoad;
import org.openqa.selenium.WebDriver;

public class HelperClass {
    private WebDriver driver(){
        return DriverManager.getDriver();
    };
    private CheckoutPage checkoutPage;
    private PaiementPage paiementPage;
    private FrameworkPropertiesLoad frameworkPropertiesLoad;

    public HelperClass() {
        this.checkoutPage=new CheckoutPage();
        frameworkPropertiesLoad = new FrameworkPropertiesLoad();
        this.paiementPage = new PaiementPage();
    }

    public void goToPaiement(){
        checkoutPage.displayPanier();
        checkoutPage.clickCheckButton();
    }
    public void goToCard(){
        paiementPage.enterInformation(frameworkPropertiesLoad.getResultat(Constantes.FULL_NAME),
                frameworkPropertiesLoad.getResultat(Constantes.ADDRESS),
                frameworkPropertiesLoad.getResultat(Constantes.CITY),
                frameworkPropertiesLoad.getResultat(Constantes.CODE_POSTAL),
                frameworkPropertiesLoad.getResultat(Constantes.COUNTRY)
        );
        paiementPage.selectShippingMethod(frameworkPropertiesLoad.getResultat(Constantes.STANDARD));
        paiementPage.selectPaymentMethod(frameworkPropertiesLoad.getResultat(Constantes.CARTE_BANCAIRE));
        //Assert.assertTrue(paiementPage.verificationPrice(),"Incohérence de prix!!");
        paiementPage.pressTotalButton();
    }
}
