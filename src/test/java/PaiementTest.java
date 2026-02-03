import Utils.Constantes;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PaiementTest extends BaseTest {
    @Test
    public void checkPaiementTest(){
        Assert.assertTrue(paiementPage.checkPagePaiementIsDisplayed(),"Une erreur d'affichage sur la page de paiement!!");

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
