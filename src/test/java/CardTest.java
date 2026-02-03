import Pages.CardPage;
import Utils.Constantes;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CardTest extends BaseTest {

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
