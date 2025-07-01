package appiumbasics;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;

public class ScrollViewDemo extends BaseTest {
	
	
	@Test
	public void scrollDemoTest() throws InterruptedException
	{
		driver.findElement(AppiumBy.accessibilityId("Views")).click();
		
		//Method-1 where to scroll is know prior
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"WebView\"))"));

		
		
		//Method-2 (using java script executor)If we donot have prior idea where to scroll if some scroll we have to do then use this method
		scrollToEndAction();//from basetest class
		//url:https://appium.github.io/appium.io/docs/en/writing-running-appium/android/android-mobile-gestures/
	
	}

}
