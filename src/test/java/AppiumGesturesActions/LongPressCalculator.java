package AppiumGesturesActions;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.net.URL;
import java.time.Duration;
import java.util.List;

public class LongPressCalculator {

    public static void main(String[] args) throws Exception {

		// 1ï¸?âƒ£ Capabilities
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

        // Example: Long press on "0" button
        WebElement zero =
                driver.findElement(AppiumBy.id(
                        "com.oneplus.calculator:id/digit_0"));

        longPress(driver, zero, 2);

        driver.quit();
    }

    // ---------- Long Press Method ----------
    static void longPress(AppiumDriver driver,
                          WebElement element,
                          int seconds) {

        int x = element.getRect().getX() + element.getRect().getWidth() / 2;
        int y = element.getRect().getY() + element.getRect().getHeight() / 2;

        PointerInput finger =
                new PointerInput(PointerInput.Kind.TOUCH, "finger");

        Sequence longPress = new Sequence(finger, 1);

        // Move to element
        longPress.addAction(finger.createPointerMove(
                Duration.ZERO,
                PointerInput.Origin.viewport(),
                x, y));

        // Finger down
        longPress.addAction(finger.createPointerDown(
                PointerInput.MouseButton.LEFT.asArg()));

        // Hold
        longPress.addAction(new org.openqa.selenium.interactions.Pause(
                finger, Duration.ofSeconds(seconds)));

        // Finger up
        longPress.addAction(finger.createPointerUp(
                PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(List.of(longPress));
    }
}
