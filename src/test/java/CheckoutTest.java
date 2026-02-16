import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;



@Listeners(Utils.ScreenShots.class)
public class CheckoutTest extends BaseTest {
    private static final Logger logger = Logger.getLogger(CheckoutTest.class);
    @BeforeMethod
    public void navigateToLogin(){
        loginIfNeeded();
    }
@Test
    public void navigateToCheckoutPage(){
        checkoutPage.displayPanier();
        Assert.assertTrue(checkoutPage.verificationMenuIsDisplayed(),"Un probleme sur l'affichage du panier!!");
        checkoutPage.clickCheckButton();
        paiementPage.checkPagePaiementIsDisplayed();
}
}
