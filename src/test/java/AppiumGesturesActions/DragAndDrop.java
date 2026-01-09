package AppiumGesturesActions;

import java.net.URL;

import org.openqa.selenium.WebElement;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.net.URL;
import java.time.Duration;
import java.util.List;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class DragAndDrop {
	public static void main(String[] args) throws Exception {

		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("OnePlus Nord CE 3 Lite 5G");
		options.setPlatformName("Android");
		options.setPlatformName("14");
		options.setAutomationName("UiAutomator2");
		options.setAppPackage("com.oneplus.calculator");
		options.setAppActivity("com.android.calculator2.Calculator");
		options.setNoReset(true);
		options.setIgnoreHiddenApiPolicyError(true);

		
		// 2ï¸?âƒ£ Driver
		AppiumDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);

		Thread.sleep(2000);



		// Locate result display
		 WebElement source =
	                driver.findElement(AppiumBy.id("com.oneplus.calculator:id/digit_9"));
		 WebElement target =
				  driver.findElement(AppiumBy.id("com.oneplus.calculator:id/digit_1"));

		
		 dragAndDrop(driver, source, target);

		//doubleTap(driver, element);
		driver.quit();
	}

	static void doubleTap(AppiumDriver driver, WebElement element) {
		SingleTapAction.tap(driver, element);
		SingleTapAction.tap(driver, element);
	}

	static void dragAndDrop(AppiumDriver driver, WebElement source, WebElement target) {


        int startX = source.getRect().getX() + source.getRect().getWidth() / 2;
        int startY = source.getRect().getY() + source.getRect().getHeight() / 2;

        int endX = target.getRect().getX() + target.getRect().getWidth() / 2;
        int endY = target.getRect().getY() + target.getRect().getHeight() / 2;

        PointerInput finger =
                new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence drag = new Sequence(finger, 1);

        // Move to source
        drag.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                startX, startY));

        // Long press
        drag.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        // Drag to target
        drag.addAction(finger.createPointerMove(
                Duration.ofMillis(800),
                PointerInput.Origin.viewport(),
                endX, endY));

        // Release
        drag.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(drag));
	}

}
