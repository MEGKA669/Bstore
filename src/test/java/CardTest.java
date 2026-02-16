import Pages.CardPage;
import Utils.Constantes;
import org.apache.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(Utils.ScreenShots.class)
public class CardTest extends BaseTest {
private static final Logger logger = Logger.getLogger(CardTest.class);
    @BeforeMethod
    public void navigateToCard(){
        loginIfNeeded();
        helperClass.goToPaiement();
        helperClass.goToCard();
    }

    //@Test
    public void checkInfoCardAndPayLinkTest(){
        Assert.assertTrue(cardPage.verificationCardPageIsDisplayed(),"Un probleme d'affichage sur la page de la finalisation du paiement!!");
        cardPage.enterLinkEmail(frameworkPropertiesLoad.getResultat(Constantes.EMAIL));
        cardPage.pay(CardPage.PayementType.LINK);
        Assert.assertTrue(cardPage.validationStatusCommand(),"le paiement a échoué, Commande refusé!");
    }
        @Test
    public void checkInfoCardAndPayStandardTest(){

        Assert.assertTrue(cardPage.verificationCardPageIsDisplayed(),"Un probleme d'affichage sur la page de la finalisation du paiement!!");

        cardPage.enterLinkEmail(
                frameworkPropertiesLoad.getResultat(Constantes.EMAIL)
                );
        cardPage.pay(CardPage.PayementType.STANDARD);
        cardPage.enterCardInformationStandard(
                frameworkPropertiesLoad.getResultat(Constantes.CARD_NUMBER),
                frameworkPropertiesLoad.getResultat(Constantes.DATE_EXP_CARD),
                frameworkPropertiesLoad.getResultat(Constantes.CVC_CARD),
                frameworkPropertiesLoad.getResultat(Constantes.FULL_NAME));
        cardPage.clickSubmitButtonStandard();
        Assert.assertTrue(cardPage.validationStatusCommand(),"le paiement a échoué, Commande refusé!");
    }
}
