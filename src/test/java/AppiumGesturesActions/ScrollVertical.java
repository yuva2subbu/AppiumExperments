package AppiumGesturesActions;

import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class ScrollVertical {
	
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

			
			// 2ï¸?âƒ£ Driver
			AppiumDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);

	        Thread.sleep(2000);

	        // Locate result display
//	        WebElement result =
//	                driver.findElement(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"com.oneplus.note:id/tv_title\" and @text=\"Mithran snacks\"]"));
//	                       

	        // Swipe LEFT on result
	        scrollDown(driver);
	        Thread.sleep(2000); 
	        driver.quit();
	    }

	
	static void scrollDown(AppiumDriver driver) {

	    Dimension size = driver.manage().window().getSize();
	    int startY = (int) (size.height * 0.7);
	    int endY = (int) (size.height * 0.3);
	    int x = size.width / 2;

	    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	    Sequence scroll = new Sequence(finger, 1);

	    scroll.addAction(finger.createPointerMove(Duration.ZERO,
	            PointerInput.Origin.viewport(), x, startY));
	    scroll.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	    scroll.addAction(finger.createPointerMove(Duration.ofMillis(800),
	            PointerInput.Origin.viewport(), x, endY));
	    scroll.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	    driver.perform(List.of(scroll));
	}


}
