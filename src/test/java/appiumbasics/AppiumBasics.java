package appiumbasics;

import java.net.MalformedURLException;
import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;

public class AppiumBasics extends BaseTest {
	@Test
public void WifiSettingName() throws MalformedURLException, URISyntaxException
{
		
		
		// Actual Automation
		//Xpath, id ,accessibility Id , classname , androidUIAutomator (Appium supported locator)
		driver.findElement(AppiumBy.accessibilityId("Preference")).click(); //Clicking the preference in app
		driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc='3. Preference dependencies']")).click();
		driver.findElement(By.id("android:id/checkbox")).click();
		driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/title' and @text='WiFi settings']")).click();
		String alerttitle=driver.findElement(By.id("android:id/alertTitle")).getText();
		Assert.assertEquals(alerttitle, "WiFi settings");
		
		driver.findElement(By.id("android:id/edit")).sendKeys("          Virus");
		driver.findElement(By.id("android:id/button1")).click();
		
}

}
