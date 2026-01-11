package AppiumGesturesActions;


	
	import io.appium.java_client.android.AndroidDriver;
	import io.appium.java_client.android.options.UiAutomator2Options;

	import java.net.URL;

	public class BrowserStackConfiguration {
	    public static void main(String[] args) throws Exception {

	        String USERNAME = "YOUR_USERNAME";
	        String ACCESS_KEY = "YOUR_ACCESS_KEY";

	        String hubURL = "https://" + USERNAME + ":" + ACCESS_KEY +
	                        "@hub-cloud.browserstack.com/wd/hub";

	        UiAutomator2Options options = new UiAutomator2Options();

	        options.setCapability("platformName", "Android");
	        options.setCapability("deviceName", "Samsung Galaxy S23");
	        options.setCapability("osVersion", "13.0");

	        // BrowserStack uploaded app ID
	        options.setCapability("app", "bs://<APP_ID>");

	        options.setCapability("project", "Mobile Automation");
	        options.setCapability("build", "Build 1");
	        options.setCapability("name", "Android Sample Test");

	        AndroidDriver driver =
	                new AndroidDriver(new URL(hubURL), options);

	        System.out.println("App launched successfully");

	        driver.quit();
	    }
	}



