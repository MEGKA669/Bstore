import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {
@Test
    public void navigateToCheckoutPage(){
        checkoutPage.displayPanier();
        Assert.assertTrue(checkoutPage.verificationMenuIsDisplayed(),"Un probleme sur l'affichage du panier!!");
        checkoutPage.clickCheckButton();
}
}
