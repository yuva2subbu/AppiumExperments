package nativeToWebView;

	
	import io.appium.java_client.AppiumBy;
	import io.appium.java_client.android.AndroidDriver;
	import io.appium.java_client.android.options.UiAutomator2Options;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;

	import java.net.URL;
	import java.util.Set;

	public class NativeToWebViewContext {

	    public static void main(String[] args) throws Exception {

	        UiAutomator2Options options = new UiAutomator2Options();
	        options.setPlatformName("Android");
	        options.setDeviceName("emulator-5554");
	        options.setAutomationName("UiAutomator2");
	        options.setApp("C:\\apps\\HybridApp.apk"); // sample hybrid app

	        AndroidDriver driver =
	                new AndroidDriver(new URL("http://127.0.0.1:4723/"), options);

	        // --------- 1️⃣ Native Context (Default) ----------
	        String username = "testuser";

	        driver.findElement(AppiumBy.id("com.demo:id/username"))
	              .sendKeys(username);

	        driver.findElement(AppiumBy.id("com.demo:id/loginBtn"))
	              .click();

	        // --------- 2️⃣ Switch to WebView ----------
	        Thread.sleep(3000); // wait for webview load

	        Set<String> contexts = driver.getContextHandles();
	        for (String context : contexts) {
	            if (context.contains("WEBVIEW")) {
	                driver.context(context);
	                break;
	            }
	        }

	        System.out.println("Current Context: " + driver.getContext());

	        // --------- 3️⃣ WebView Validation ----------
	        WebElement userLabel =
	                driver.findElement(By.id("usernameLabel"));

	        String displayedUser = userLabel.getText();
	        System.out.println("User in WebView: " + displayedUser);

	        // --------- 4️⃣ Switch Back to Native ----------
	        driver.context("NATIVE_APP");

	        driver.findElement(AppiumBy.id("com.demo:id/confirmBtn"))
	              .click();

	        driver.quit();
	    }
	}



