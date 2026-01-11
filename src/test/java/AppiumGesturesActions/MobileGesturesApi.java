package AppiumGesturesActions;

public class MobileGesturesApi {
	/*
	Short answer: **YES 👍**
	In **Appium 2.x**, apart from `PointerInput + Sequence`, there are **TWO other valid, NON-DEPRECATED ways** to perform mobile gestures.

	I’ll explain **ALL options clearly**, and tell you **which one to use in real projects**.

	---

	# ✅ 1️⃣ Appium Mobile Gesture APIs (BEST & SIMPLEST)

	👉 **Recommended for Android & iOS**

	Appium provides **built-in mobile commands** like:

	* `mobile: swipe`
	* `mobile: dragGesture`
	* `mobile: scrollGesture`
	* `mobile: longClickGesture`
	* `mobile: pinchOpenGesture`
	* `mobile: pinchCloseGesture`

	### ✔ No PointerInput

	### ✔ Very clean

	### ✔ Stable

	### ✔ Used in REAL projects

	---

	## 🔹 Example: Drag & Drop (Android)

	```java
	JavascriptExecutor js = (JavascriptExecutor) driver;

	js.executeScript("mobile: dragGesture", Map.of(
	    "elementId", ((RemoteWebElement) source).getId(),
	    "endX", 500,
	    "endY", 800
	));
	```

	### 🔑 Explanation

	* Appium internally handles touch
	* You only specify **start element + end point**
	* Much easier than W3C actions

	---

	## 🔹 Example: Long Press

	```java
	js.executeScript("mobile: longClickGesture", Map.of(
	    "elementId", ((RemoteWebElement) element).getId(),
	    "duration", 2000
	));
	```

	---

	## 🔹 Example: Swipe

	```java
	js.executeScript("mobile: swipeGesture", Map.of(
	    "left", 100,
	    "top", 500,
	    "width", 300,
	    "height", 200,
	    "direction", "left",
	    "percent", 0.75
	));
	```

	---

	## 🔹 Example: Scroll Until Visible

	```java
	boolean canScrollMore = true;

	while (canScrollMore) {
	    canScrollMore = (Boolean) js.executeScript(
	        "mobile: scrollGesture",
	        Map.of(
	            "left", 100,
	            "top", 300,
	            "width", 600,
	            "height", 900,
	            "direction", "down",
	            "percent", 0.7
	        )
	    );
	}
	```

	---

	# ✅ 2️⃣ Android UiScrollable (ANDROID ONLY)

	👉 Very popular in interviews
	👉 Works only on Android

	### 🔹 Example: Scroll to Text

	```java
	driver.findElement(AppiumBy.androidUIAutomator(
	    "new UiScrollable(new UiSelector().scrollable(true))" +
	    ".scrollIntoView(new UiSelector().text(\"Drag and Drop\"))"
	));
	```

	### ⚠️ Limitations

	❌ Android only
	❌ Not flexible for complex gestures

	---

	# ❌ 3️⃣ TouchAction (DEPRECATED)

	```java
	// DO NOT USE ❌
	new TouchAction(driver)
	        .press(...)
	        .moveTo(...)
	        .release()
	        .perform();
	```

	🚫 Removed in Appium 2
	🚫 Fails in new versions

	---

	# 📊 COMPARISON TABLE

	| Method                  | Status       | Platform      | Recommendation |
	| ----------------------- | ------------ | ------------- | -------------- |
	| Mobile Gesture APIs     | ✅ Active     | Android + iOS | ⭐⭐⭐⭐⭐          |
	| PointerInput + Sequence | ✅ Active     | Android + iOS | ⭐⭐⭐            |
	| UiScrollable            | ✅ Active     | Android only  | ⭐⭐             |
	| TouchAction             | ❌ Deprecated | —             | ❌              |

	---

	# 🎯 REAL-PROJECT BEST PRACTICE

	> **Use `mobile:*Gesture` APIs in framework utilities**

	Example:

	```java
	GestureUtils.dragAndDrop(source, endX, endY);
	GestureUtils.scrollDown();
	GestureUtils.longPress(element);
	```

	This:
	✔ Improves readability
	✔ Reduces flakiness
	✔ Easier maintenance

	---

	# 🎤 Interview-Ready Answer

	> “In Appium 2.x, apart from W3C Pointer Actions, we can perform mobile gestures using Appium’s built-in `mobile:*Gesture` commands via JavaScriptExecutor, which is the recommended and cleaner approach.”

	---

	If you want, next I can:

	* ✅ Convert drag & drop to **mobile:dragGesture**
	* ✅ Create **GestureUtils** common class
	* ✅ Android + iOS **single gesture framework**
	* ✅ TestNG + POM structure

	Just say 👍
*/

}
