package factory;

import java.io.FileReader;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.DesiredCapabilities;


public class BaseClass {
	static WebDriver driver;
	static Properties p;
	static Logger logger;
	
	public static WebDriver initializeBrowser() throws IOException 
	
	{
		if(getProperties().getProperty("execution_env").equalsIgnoreCase("local")) {
			
			DesiredCapabilities capabilites = new DesiredCapabilities();
			//os
			if(getProperties().getProperty("os").equalsIgnoreCase("windows")) {
				capabilites.setPlatform(Platform.WIN11);
			}else if(getProperties().getProperty("os").equalsIgnoreCase("mac")) {
				capabilites.setPlatform(Platform.MAC);
			}else {
				System.out.println("No matching OS found...");
			}
			
			//Browser
			switch (getProperties().getProperty("browser").toLowerCase()) {
			case "chrome":
				driver= new ChromeDriver();
				
				break;
			case "edge":
				driver = new EdgeDriver();
				break;

			default:
				System.out.println("No default BROWSER found");
				break;
			}
		}
		
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver;
		
		
	}
	public static WebDriver getDriver() {
		return driver;
	}
	public static Properties getProperties() throws IOException {
		FileReader file = new FileReader(System.getProperty("user.dir")+"\\src\\test\\resources\\config.properties");
		p= new Properties();
		p.load(file);
		return p;
		
	}
	public static Logger getLogger() {
		logger = LogManager.getLogger();
		return logger;
	}
	

}
