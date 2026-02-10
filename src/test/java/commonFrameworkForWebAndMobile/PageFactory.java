package commonFrameworkForWebAndMobile;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

public class PageFactory {
	static WebDriver webdriver;
	 static ThreadLocal<WebDriver> driver;

public static Login getLoginPage(String platform) {
	
	switch(platform.toLowerCase()) {
	
	case "web":
	return new BrowserLogin();
	
	case "android":
	return new AndroidLogin();
		
	case "ios":
		return new IOSLogin();
		
	 default:
		throw new RuntimeException("Invalid platform"+platform);
	
}
}

}
