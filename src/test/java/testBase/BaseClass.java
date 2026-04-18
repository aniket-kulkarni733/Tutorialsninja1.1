package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URI;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.text.RandomStringGenerator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
	public static WebDriver driver;
	public Logger logger;
	public Properties pr;
	
	@BeforeClass (groups = {"Sanity","Regression","Master"})
	@Parameters({"os","browser"})
	public void setup(String os, String br) throws IOException
	{
		// Loading config.properties file
		FileReader file = new FileReader("./src//test//resources//config.properties");
		pr = new Properties();
		pr.load(file);
		
		logger = LogManager.getLogger(this.getClass());
		
		// Selenium Grid configuration
		
		if(pr.getProperty("execution_env").equalsIgnoreCase("remote"))
				{
					DesiredCapabilities capabilities = new DesiredCapabilities();
					
					//os
					if(os.equalsIgnoreCase("windows"))
					{
						capabilities.setPlatform(Platform.WIN11);
					}
					else if (os.equalsIgnoreCase("mac"))
					{
						capabilities.setPlatform(Platform.MAC);
					}
					else if (os.equalsIgnoreCase("linux"))
					{
						capabilities.setPlatform(Platform.LINUX);
					}
					else
					{
						System.out.println("No matching os");
						return;
					}
					// browser
					
					switch(br.toLowerCase())
					{
					case "chrome": capabilities.setBrowserName("chrome"); break;
					case "edge": capabilities.setBrowserName("MicrosoftEdge"); break;
					case "firefox": capabilities.setBrowserName("firefox"); break;			
					default : System.out.println("No matching browser"); return;
					}
					
					//driver=new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),capabilities);
					driver = new RemoteWebDriver(URI.create("http://localhost:4444").toURL(),capabilities);
				}
		
		if (pr.getProperty("execution_env").equalsIgnoreCase("local"))
		{
			switch(br.toLowerCase())
			{
			case "chrome" : driver = new ChromeDriver();break;
			case "edge" : driver = new EdgeDriver(); break;
			case "firefox" : driver = new FirefoxDriver(); break;
			default : System.out.println("Browser not found");return;
			}
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(pr.getProperty("url")); // taking url from properties file
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups = {"Sanity","Regression","Master"})
	public void tearDown()
	{
		if (driver != null) {
		    driver.quit();
		}
	}
	
	private static final RandomStringGenerator ALPHA =
	        new RandomStringGenerator.Builder().withinRange('a', 'z').build();

	private static final RandomStringGenerator NUMERIC =
	        new RandomStringGenerator.Builder().withinRange('0', '9').build();

	public String randomString() {
	    return ALPHA.generate(5);
	}

	public String randomNumber() {
	    return NUMERIC.generate(5);
	}

	public String randomAlphanumeric() {
	    return ALPHA.generate(3) + "@" + NUMERIC.generate(3);
	}
	
	/*@SuppressWarnings("deprecation")
	public String randomString() {
		String generatedString = RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	@SuppressWarnings("deprecation")
	public String randomNumber()
	{
		String generatedString = RandomStringUtils.randomNumeric(5);
		return generatedString;
	}
	
	@SuppressWarnings("deprecation")
	public String randomAlphanumeric()
	{
		String str = RandomStringUtils.randomAlphabetic(3);
		String num = RandomStringUtils.randomNumeric(3);
		
		return (str + "@" + num);
	}*/
	
	public String captureScreen(String tname) throws IOException
	{
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		//String targetFilePath = System.getProperty("user.dir")+ "\\screenshots\\" + tname + "_" + timeStamp + ".png";
		String targetFilePath = System.getProperty("user.dir") 
	            + File.separator + "screenshots" 
	            + File.separator + tname + "_" + timeStamp + ".png";

		File targetFile = new File(targetFilePath);
		
		//sourceFile.renameTo(targetFile);
		 FileUtils.copyFile(sourceFile, targetFile);
		
		return targetFilePath;
	}
}
