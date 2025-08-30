package com.qa.api.utils;
import java.util.UUID;

public class StringUtils {
	public static String getRandomEmailId()
	{
		String randomUUID = UUID.randomUUID().toString().replace("-", "").substring(0, 10);
        return "user_" + randomUUID + "@testmail.com";
		
	}

}
