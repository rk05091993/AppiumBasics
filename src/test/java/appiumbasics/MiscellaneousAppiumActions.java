package appiumbasics;

import java.net.MalformedURLException;
import java.net.URISyntaxException;

import org.openqa.selenium.By;
import org.openqa.selenium.DeviceRotation;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;

public class MiscellaneousAppiumActions extends BaseTest {

	
	
	
	
	@Test
	public void WifiSettingName() throws MalformedURLException, URISyntaxException
	{
			//here we have requirement to turn this thing from potrait to landscape mode
			
			// Actual Automation
			//Xpath, id ,accessibility Id , classname , androidUIAutomator (Appium supported locator)
		
		         //adb shell dumpsys window | grep -E 'mCurrentFocus'  - MAC
				// adb shell dumpsys window | find "mCurrentFocus"  - Windows
		//io.appium.android.apis/io.appium.android.apis.preference.PreferenceDependencies
		
		Activity activity=new Activity("io.appium.android.apis", "io.appium.android.apis.preference.PreferenceDependencies");
		((JavascriptExecutor) driver).executeScript("mobile: startActivity", ImmutableMap.of("intent","io.appium.android.apis/io.appium.android.apis.preference.PreferenceDependencies"));
			    
			
			driver.findElement(AppiumBy.accessibilityId("Preference")).click(); //Clicking the preference in app
			driver.findElement(AppiumBy.xpath("//android.widget.TextView[@content-desc='3. Preference dependencies']")).click();
			driver.findElement(By.id("android:id/checkbox")).click();
			
			//1)device rotation(Portrait to landscape)
			DeviceRotation landscape=new DeviceRotation(0, 0, 90);
			driver.rotate(landscape);
			
			driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/title' and @text='WiFi settings']")).click();
			String alerttitle=driver.findElement(By.id("android:id/alertTitle")).getText();
			Assert.assertEquals(alerttitle, "WiFi settings");
			
			//2)copy paste (copy to clipboard)
			driver.setClipboardText("Virus");
			
			driver.findElement(By.id("android:id/edit")).sendKeys(driver.getClipboardText());
			driver.pressKey(new KeyEvent(AndroidKey.ENTER));
			driver.findElement(By.id("android:id/button1")).click();
			
			//3) If we want to press the back , enter button and all 
			driver.pressKey(new KeyEvent(AndroidKey.BACK));
			driver.pressKey(new KeyEvent(AndroidKey.HOME));
			
			
	}

	
}
