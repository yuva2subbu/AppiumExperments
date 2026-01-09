package AppiumGesturesActions;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.InteractsWithApps;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.android.nativekey.AndroidKey;
import io.appium.java_client.android.nativekey.KeyEvent;
import io.appium.java_client.remote.SupportsRotation;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import io.appium.java_client.touch.LongPressOptions;
import io.appium.java_client.TouchAction;

import org.openqa.selenium.ScreenOrientation;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import com.sun.tools.javac.util.List;

import java.net.URL;
import java.time.Duration;

public class CalculatorMobileActions {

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

		// 3ï¸?âƒ£ TAP ACTIONS (Addition)
		tap(driver, "digit_9");
		tap(driver, "op_add");
		tap(driver, "digit_1");
		tap(driver, "eq");

		printResult(driver, "Addition");

		// 6ï¸?âƒ£ ROTATE DEVICE
		((SupportsRotation) driver).rotate(ScreenOrientation.LANDSCAPE);
		Thread.sleep(2000);
		((SupportsRotation) driver).rotate(ScreenOrientation.PORTRAIT);

		// 7ï¸?âƒ£ BACKGROUND APP
		((InteractsWithApps) driver).runAppInBackground(Duration.ofSeconds(3));


		// 1ï¸?âƒ£1ï¸?âƒ£ PRESS BACK KEY
	//	((AndroidDriver) driver).pressKey(new KeyEvent(AndroidKey.BACK));

		// 1ï¸?âƒ£2ï¸?âƒ£ QUIT
		driver.quit();
	}

	// ---------- Utility Methods ----------



	static void tap(AppiumDriver driver, String id) {
		driver.findElement(AppiumBy.id("com.oneplus.calculator:id/" + id)).click();
	}

	
	

	static void printResult(AppiumDriver driver, String operation) {
		WebElement result = driver.findElement(AppiumBy.id("com.oneplus.calculator:id/result"));
		System.out.println(operation + " Result: " + result.getText());
	}
}
