package com.vinay.automation.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader
{

    private static Properties properties;

    public static void loadProperties()
    {
        properties = new Properties();

        /*instead of reading the file using its physical project path, we'll load it from the classpath.

        Why? Maven copies config.properties into target/test-classes. This approach works more reliably when we eventually run tests through Docker.*/


        try(InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties"))
        {
            //getResourceAsStream() loads the file from the classpath.


            if(input == null)
                throw new RuntimeException("config.properties file not found!");

            properties.load(input);
        }

        catch(IOException e)
        {
            throw new RuntimeException("Failed to load config properties", e);
        }
    }

    public static String getProperty(String key)
    {
        if(properties == null)
            loadProperties();

        return properties.getProperty(key);
    }

}
