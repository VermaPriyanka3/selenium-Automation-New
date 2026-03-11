package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
public class ConfigReader {
	
	//Private static : make the peroperty available to all the class
	//static : so we can load them and user it anywhere
	private static Properties prop = new Properties(); 
	
	static {
		try (InputStream input = ConfigReader.class.getClassLoader()
				.getResourceAsStream("config.properties")){
			if (input ==null) {
				throw new RuntimeException("config.properties File not found");
			}
			prop.load(input);//read all key value pairs 
		}
		catch(IOException e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to load config.properties file.");
			
		}
	}
	
	//Get a property bykey 
	public static String getProperty(String key) {
		return prop.getProperty(key);
	}
	
}
