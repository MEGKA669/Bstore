package Utils;


import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class FrameworkPropertiesLoad {

    private String resultat ;
    private InputStream inputStream;

public String getResultat (String key){
    try {
        Properties properties = new Properties();
        String fileName = Constantes.FILENAME;

        inputStream = getClass().getClassLoader().getResourceAsStream(fileName);

        if(inputStream != null){
            properties.load(inputStream);
        }else
            throw new FileNotFoundException(Constantes.FILENOTFOUNDEXCEPTION);
        String valeurKey =properties.getProperty(key);
        this.resultat = valeurKey;
    } catch (IOException e) {
        e.printStackTrace();
    }

    return resultat;
}

}
