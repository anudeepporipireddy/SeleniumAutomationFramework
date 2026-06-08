package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	static Properties prop;
	
	public static void loadproperties() throws IOException {
		FileInputStream file = new FileInputStream("src/config/config.properties");
		prop = new Properties();
		prop.load(file);
	}
	public static String getproperty(String key) {
		return prop.getProperty(key);
	}
}