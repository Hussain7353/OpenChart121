package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger; //Log4j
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
public Logger logger; //Log4j
public Properties p;
	
	@BeforeClass(groups= {"Sanity","Regression","Master","DataDriven"})
	@Parameters({"os","browser"})
	public void setup(String os, String br) throws IOException
	{
		//Loading Config.Properties file
		
		FileReader file= new FileReader(System.getProperty("user.dir")+"/src/test/resources/Config.properties");
		p=new Properties();
		p.load(file);
		
		
		logger=LogManager.getLogger(this.getClass()); // Log4j
	
		if(p.getProperty("Execution_env").equalsIgnoreCase("Remote"))
		{
			DesiredCapabilities capability=new DesiredCapabilities();
			
			//os
			
			if(os.equalsIgnoreCase("windows"))
			{
				capability.setPlatform(Platform.WIN11); 
			}
			else if(os.equalsIgnoreCase("linux"))
			{
				capability.setPlatform(Platform.LINUX);
			}
			else if (os.equalsIgnoreCase("mac"))
			{
				capability.setPlatform(Platform.MAC);
			}
			else
			{
				System.out.println("No Machimg OS..");
				return;
			}
			//Browser
				switch(br.toLowerCase())
				{
				case "chrome": capability.setBrowserName("chrome"); break;
				case "edge": capability.setBrowserName("MicrosoftEdge"); break;
				case "firefox": capability.setBrowserName("firefox");break;
				default: System.out.println("Invalid Brouser");return;
				}
			driver= new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),capability);
			
		}
		if(p.getProperty("Execution_env").equalsIgnoreCase("local"))
		{
			switch(br.toLowerCase())
			{
			case "chrome": driver=new ChromeDriver();break;
			case "edge" : driver= new EdgeDriver();break;
			case "firefox": driver= new FirefoxDriver();break;
			default : System.out.println("Invalid Browser...");return;
			}
		}
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(p.getProperty("appURL"));
		driver.manage().window().maximize();
		
	}
	
	@AfterClass(groups= {"Sanity","Regression","Master","DataDriven"})
	public void TearDown()
	{
		driver.quit();
	}
	
	public String randomString()
	{
		String generatedString= RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	public String  randomNumber()
	{
		String generatedNumber= RandomStringUtils.randomNumeric(10);
		return generatedNumber;
		
	}
	
	public String RandomAlpaNumaric()
	{
		String generatedAlfanumeric= RandomStringUtils.randomAlphanumeric(5);
		return generatedAlfanumeric;
		
	}
	
	public String captureScreen(String tname) throws IOException {
		
		String timestamp=new SimpleDateFormat("yyyyMMddmmss").format(new Date());
		
		TakesScreenshot takescreenshot= (TakesScreenshot)driver;
		File source= takescreenshot.getScreenshotAs(OutputType.FILE);
		String targetfilepath= System.getProperty("user.dir")+"\\screenshots\\"+ tname+ " "+ timestamp;
		File targetfile= new File(targetfilepath);
		
		source.renameTo(targetfile);
		
		return targetfilepath;
	}
	
	
}
