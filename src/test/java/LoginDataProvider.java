import org.testng.annotations.DataProvider;

public class LoginDataProvider {

    @DataProvider(name = "bstoreData")
    public Object[][] bstoreDataFeed(){
        Object[][] bstoreDataTest = new Object[2][2];
        bstoreDataTest[0][0] = "megkagaming@gmail.com";
        bstoreDataTest[0][1] = "Ahceneaitidir2025+";
        bstoreDataTest[1][0] = "aitidirahcene@outlook.fr";
        bstoreDataTest[1][1] = "Ahceneaitidir2025+";
        return bstoreDataTest;
    }
}
