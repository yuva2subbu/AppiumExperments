package commonFrameworkForWebAndMobile;

import org.openqa.selenium.WebDriver;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.ios.IOSDriver;

public class IOSLogin implements Login{
	
	private static ThreadLocal<WebDriver> driver = DriverManager.getDriver();
	
	

//	public IOSLogin(ThreadLocal<WebDriver> driver) {
//		this.driver = driver;
//	}

	@Override
	public void login() {
		// TODO Auto-generated method stub
		((WebDriver) driver).findElement(AppiumBy.accessibilityId("dfsfs"));
	}

}
