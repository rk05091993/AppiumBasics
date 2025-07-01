package appiumbasics;

import java.net.MalformedURLException;
import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;

public class LongPress extends BaseTest {
	@Test
public void longPressGesture() throws MalformedURLException, URISyntaxException
{
		
		
		// Actual Automation
		//Xpath, id ,accessibility Id , classname , androidUIAutomator (Appium support locator)
		
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		driver.findElement(AppiumBy.accessibilityId("Expandable Lists")).click();
		driver.findElement(AppiumBy.accessibilityId("1. Custom Adapter")).click();
		WebElement elec = driver.findElement(By.xpath("//android.widget.TextView[@text='People Names']"));
		//((JavascriptExecutor)driver).executeScript("mobile: longClickGesture", //Here we use Javascript executor this all information we get from official docs 
				//ImmutableMap.of("elementId",(RemoteWebElement)elec,"duration",2000)); //here map needs keys and value pair 2000 is values and elec is key
		longPressAction(elec);// It is in the Base Test class and this logic is implemented again and again
		String menuText = driver.findElement(By.id("android:id/title")).getText();
		Assert.assertEquals(menuText, "Sample menu");
}

}
