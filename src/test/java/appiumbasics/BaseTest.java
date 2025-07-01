package appiumbasics;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class BaseTest {
	
	public AndroidDriver driver; //We have declared it globally so that we can access it to any of the class
	public AppiumDriverLocalService service;
	
	
	@BeforeClass
	public void configureAppium() throws MalformedURLException, URISyntaxException
	{
		//code to start the server automatic not manually from cmd
				 service=new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\rosha\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
				     .withIPAddress("127.0.0.1").usingPort(4723).build();
				
				service.start();
				//Android Driver
				//Appium code-->Appium Server--->Mobile Device
				UiAutomator2Options options=new UiAutomator2Options();
				options.setDeviceName("RoshanPhone");//Device name from android studio
				options.setApp("E:\\Eclipse Project\\AppiumBasics\\src\\test\\java\\resources\\ApiDemos-debug.apk");//It is the location of apk file
				 driver=new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(),options);// From Java 20 and plus URL direct is depricated we have to do URI to URL conversion
				 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	public void longPressAction(WebElement elec)
	{
		((JavascriptExecutor)driver).executeScript("mobile: longClickGesture", //Here we use Javascript executor this all information we get from official docs 
		ImmutableMap.of("elementId",(RemoteWebElement)elec,"duration",2000)); //here map needs keys and value pair 2000 is values and elec is key
		
	}
	
	public void scrollToEndAction()
	{
		boolean canScrollMore;
		//this will scroll until end
		do {
			canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
				    "left", 100, "top", 100, "width", 200, "height", 200,
				    "direction", "down",
				    "percent", 3.0
				));
			
		} while (canScrollMore);
	}
	
	
	public void swipeAction(WebElement ele,String direction)
	{
		((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
		        "elementId", ((RemoteWebElement) ele).getId(),
		        "direction", direction,
		        "percent", 0.75
		    ));
	}
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	   service.stop();

}
}
