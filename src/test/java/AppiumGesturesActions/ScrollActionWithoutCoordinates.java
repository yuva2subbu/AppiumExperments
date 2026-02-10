package AppiumGesturesActions;

import java.net.URL;

import org.openqa.selenium.WebElement;



import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class ScrollActionWithoutCoordinates {
	
	
	  public static void main(String[] args) throws Exception {

			UiAutomator2Options options = new UiAutomator2Options();
			options.setDeviceName("OnePlus Nord CE 3 Lite 5G");
			options.setPlatformName("Android");
			options.setPlatformName("14");
			options.setAutomationName("UiAutomator2");
			options.setAppPackage("com.oneplus.note");
			options.setAppActivity("com.nearme.note.main.MainActivity");
			options.setNoReset(true);
			options.setIgnoreHiddenApiPolicyError(true);

			
			// 2�?⃣ Driver
			AppiumDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);

	        Thread.sleep(2000);

	        // Locate result display
//	        WebElement result =
//	                driver.findElement(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"com.oneplus.note:id/tv_title\" and @text=\"Mithran snacks\"]"));
//	                       

	      
	        androidSwipe("Mithran snacks", driver);
	        Thread.sleep(2000); 
	        driver.quit();
	    
	  }
	  
	/**
	 *
	 * @Description This method is used to scroll screen in the android
	 * @param mobile element
	 * 
	 */
	
	public static void androidSwipe(String value, AppiumDriver driver) {
		try {
			Thread.sleep(3000);
			driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true).instance(0)).scrollIntoView(new UiSelector().textContains(\""+value+"\").instance(0))"));
			//test.log(Status.PASS, "Successfully scrolled to the " + value);
		} catch (Exception e) {
			//test.log(Status.FAIL, "Failed to scroll to the " + value);
		} 
	
	}

}
