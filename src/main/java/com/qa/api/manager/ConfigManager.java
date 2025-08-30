package com.qa.api.manager;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
/*/The ConfigManager class helps your test framework read and reuse config values (like base URL, token, timeouts) from a .properties file,
making the code clean and easily configurable.*/

public class ConfigManager {
	
	private static Properties properties=new Properties();
	
	
	static {
		
	InputStream input=	ConfigManager.class.getClassLoader().getResourceAsStream("config/config.properties");
	
	if(input !=null)
	{
		try {
			properties.load(input);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	}
	
	public static String get(String key) {
		
		return properties.getProperty(key);
	}

	public static void set(String key, String value)
	{
		properties.setProperty(key, value);
	}
}
