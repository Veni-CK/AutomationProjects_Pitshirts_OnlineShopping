package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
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
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
 
	public static WebDriver driver;
	//public static Logger logger;
	public Properties p;
	
	public static Logger logger = LogManager.getLogger(BaseClass.class);
		
	@BeforeClass(groups= {"Sanity","Regression","Master","DataDriven"})
	@Parameters({"os","browser"})
				public void setUp(String os,String br) throws IOException{
	//loading config.properties file
				FileReader file=new FileReader("./src/test/resources/config.properties");
				p=new Properties();
					p.load(file);
	
				
	
	
				DesiredCapabilities capabilities = null;
					if(p.getProperty("execution_env").equalsIgnoreCase("remote")){
				capabilities=new DesiredCapabilities();
	
	//os
	if(os.equalsIgnoreCase("windows")){
							capabilities.setPlatform(Platform.WIN11);
	}
						else if(os.equalsIgnoreCase("linux"))
	{
						capabilities.setPlatform(Platform.LINUX);
	}
					else if(os.equalsIgnoreCase("mac")){
						capabilities.setPlatform(Platform.MAC);
	}
	             else
						{	System.out.println("No matching os");
							return;
	}
	
	//browser
						switch(br.toLowerCase())
  {
					case"chrome":capabilities.setBrowserName("chrome");break;
						case"edge":capabilities.setBrowserName("MicrosoftEdge");break;
						case"firefox":capabilities.setBrowserName("firefox");break;
						default:System.out.println("No matching browser");return;
	}
	}

		            if(p.getProperty("execution_env").equalsIgnoreCase("local")){
	
		            	switch(br.toLowerCase())
						{
						case"chrome":driver=new ChromeDriver();break;
						case"edge":driver=new EdgeDriver();break;
					case"firefox":driver=new FirefoxDriver();break;
						default:System.out.println("Invalid Browser Name");return;
	}
 }

	
		            //driver=new RemoteWebDriver(new URL("http://192.168.29.177:4444/wd/hub"),capabilities);
	
	
				driver.manage().deleteAllCookies();
					driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	               //driver.get("https://tutorialsninja.com/demo/");
					driver.get(p.getProperty("appURL2"));
					driver.manage().window().maximize();
				}
				@AfterClass(groups= {"Sanity","Regression","Master","DataDriven"})
				public void tearDown(){
					driver.quit();
				}
	
				public String randomString(){
				  String generatedstring=RandomStringUtils.randomAlphabetic(5);
				  return generatedstring;
				}
	
			public String randomNumber(){
					String generatednumber=RandomStringUtils.randomNumeric(10);
					return generatednumber;
				}
	
				public String randomAlphaNumeric(){
					String generatedstring=RandomStringUtils.randomAlphabetic(3);
					String generatednumber=RandomStringUtils.randomNumeric(3);
					return (generatedstring+"@"+generatednumber);
				}
				public String captureScreen(String tname) {
	
					String timeStamp=new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
					TakesScreenshot takesScreenshot=(TakesScreenshot)driver;
					File sourceFile=takesScreenshot.getScreenshotAs(OutputType.FILE);
	
					String targetFilePath=System.getProperty("user.dir")+"/screenshots/"+tname+"_"+timeStamp+".png";
					File targetFile=new File(targetFilePath);
					sourceFile.renameTo(targetFile);
	
					return targetFilePath;
				}

}
