import Utils.Constantes;
import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.apache.log4j.Logger;

import java.time.Duration;
@Listeners(Utils.ScreenShots.class)
public class ShopTest extends BaseTest {
    private static final Logger logger = Logger.getLogger(ShopTest.class);
    @BeforeMethod
    public void navigateToLogin(){
        Allure.step("l'utilisateur se connecte s'il est pas déja fait");
        loginIfNeeded();
    }
    @Test
    @Description("Vérifier qu'un utilisateur peut ajouter un produit au panier")
    public void addProductToPanier(){
        Allure.step("l'utilisateur choisi un produit dans la liste des produits");
        shopPage.choiceProduct();
        Allure.step("vérification que la page du produit est affiché");
        Assert.assertTrue(shopPage.pageProductIsDisplayed());
        Allure.step("l'utilisateur choisi une option sur le produit choisi");
        shopPage.choiceSize(Constantes.SIZES);
        Allure.step("l'utilisateur clique sur le bouton ajouter le produit au panier");
        shopPage.addProduct();
        Allure.step("vérification que le produit est bien ajouté au panier");
        Assert.assertTrue(shopPage.verificationProductAddSucc());
    }
}
