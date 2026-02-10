package commonFrameworkForWebAndMobile;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;

public class DriverManager {
	
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

	public static void setDriver(String platform) throws MalformedURLException {
		switch(platform.toLowerCase()) {
		
		case "chrome":
			 driver.set(new ChromeDriver());
			 
		case "edge":
			 driver.set(new InternetExplorerDriver());
		
		case "andorid":
			UiAutomator2Options ui = new UiAutomator2Options();
			ui.setPlatformName("android");
			ui.setDeviceName("android device");
			ui.setAppPackage("appPackage");
			ui.setAppActivity("appActivity");
		
			driver.set(new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"),ui));
			
		case "ios":
			XCUITestOptions xcui = new XCUITestOptions();
			xcui.setPlatformName("ios");
			xcui.setDeviceName("iPhone 14");
			xcui.setUdid("xxvxvcxvx");
		
		
			driver.set(new IOSDriver(new URL("http://127.0.0.1:4723/wd/hub"),xcui));
			
		 default:
			throw new RuntimeException("Invalid platform"+platform);
				
	}
	}
	public static ThreadLocal<WebDriver> getDriver() {
		return (ThreadLocal<WebDriver>) driver.get();
	}

}
