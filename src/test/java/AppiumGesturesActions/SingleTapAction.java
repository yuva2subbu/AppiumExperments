package AppiumGesturesActions;

import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class SingleTapAction {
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
	        WebElement result =
	                driver.findElement(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"com.oneplus.note:id/tv_title\" and @text=\"My Dates\"]"));
	                       

	        // Swipe LEFT on result
	        tap(driver, result);

	        driver.quit();
	 }

	static void tap(AppiumDriver driver, WebElement element) {
	    int x = element.getRect().getX() + element.getRect().getWidth() / 2;
	    int y = element.getRect().getY() + element.getRect().getHeight() / 2;

	    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	    Sequence tap = new Sequence(finger, 1);

	    tap.addAction(finger.createPointerMove(Duration.ZERO,PointerInput.Origin.viewport(), x, y));
	    tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
	    tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

	    driver.perform(List.of(tap));
	}

}
