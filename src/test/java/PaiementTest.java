    import Utils.Constantes;
    import org.testng.Assert;
    import org.testng.annotations.BeforeMethod;
    import org.testng.annotations.Listeners;
    import org.testng.annotations.Test;
    import org.apache.log4j.Logger;
@Listeners(Utils.ScreenShots.class)
    public class PaiementTest extends BaseTest {
    private static final Logger logger = Logger.getLogger(PaiementTest.class);
        @BeforeMethod
        public void navigateToPaiement(){
            loginIfNeeded();
            helperClass.goToPaiement();
        }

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
            cardPage.verificationCardPageIsDisplayed();
        }
    }
