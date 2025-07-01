package appiumbasics;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.Activity;

public class DirectOpeningToDestination extends BaseTest {
	
	@Test
	
public void directOpeningToDestination()
{       
		
		//Install adb if not installed and set the path in environment variable(url:https://developer.android.com/tools/releases/platform-tools)
		//adb device in cmd
		//adb shell dumpsys window | grep -E 'mCurrentFocus'  - MAC  (cmd)
		// adb shell dumpsys window | find "mCurrentFocus"  - Windows(cmd)
		// we will get=io.appium.android.apis/io.appium.android.apis.preference.PreferenceDependencies
		
		
	Activity activity=new Activity("io.appium.android.apis", "io.appium.android.apis.preference.PreferenceDependencies");
	((JavascriptExecutor) driver).executeScript("mobile: startActivity", ImmutableMap.of("intent","io.appium.android.apis/io.appium.android.apis.preference.PreferenceDependencies"));
	driver.findElement(By.id("android:id/checkbox")).click();
	driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/title' and @text='WiFi settings']")).click();
	String alerttitle=driver.findElement(By.id("android:id/alertTitle")).getText();
	Assert.assertEquals(alerttitle, "WiFi settings");
	
	driver.findElement(By.id("android:id/edit")).sendKeys("          Virus");
	driver.findElement(By.id("android:id/button1")).click();
}

}
