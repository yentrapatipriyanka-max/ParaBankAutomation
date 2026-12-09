package GenericUtility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility {
    public String getDataFromPropertiesFile(String key) throws Throwable {
        FileInputStream fis = new FileInputStream("./src/test/resources/cd.properties");
        Properties pObj = new Properties();
        pObj.load(fis);
        return pObj.getProperty(key);
    }

	public String getDataFromPropertyFile(String propertypath, String string) {

		return null;
	}

	public int getDataFromExcelFile(String excelpath, String string, int i, int j) {
		
		return 0;
	}
}