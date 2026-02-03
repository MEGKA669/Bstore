import Utils.Constantes;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ShopTest extends BaseTest {
    @BeforeMethod
    public void navigateToLogin(){
        loginIfNeeded();
    }
    @Test
    public void addProductToPanier(){
        shopPage.choiceProduct();
        Assert.assertTrue(shopPage.pageProductIsDisplayed());
        shopPage.choiceSize(Constantes.SIZES);
        shopPage.addProduct();
        Assert.assertTrue(shopPage.verificationProductAddSucc());
    }
}
