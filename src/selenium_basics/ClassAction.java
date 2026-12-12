package selenium_basics;

//=========================================================================
//WHAT IS THE CONCEPT?
//The Actions class in Selenium WebDriver is a user-facing API for building
//and executing complex mouse, keyboard, and composite pointer interactions
//(such as mouse hover, double-click, right-click, drag-and-drop, and key
//combinations) that standard WebElement methods like .click() or .sendKeys()
//cannot handle reliably on their own.
//
//WHY IS IT USED?
//1. Hidden / Dynamic Menus: Dropdown menus or tooltips that only appear when
// the user hovers over a parent element cannot be clicked until hovered.
//2. Advanced Mouse & Keyboard Gestures: Context menus (right-click), double-
// clicks, drag-and-drop sliders/cards, and modifier keys (Shift, Ctrl)
// require low-level interaction sequences.
//3. Always Requires .perform(): Actions methods build an action chain;
// nothing executes in the browser until .perform() is called.
//
//WHERE IS IT IMPLEMENTED IN THE REAL WORLD?
//1. E-Commerce & Navigation Menus: Hovering over top navigation categories
// ("Electronics", "Men", "Categories") to reveal sub-menus and click links.
//2. Interactive Boards & Builders: Drag-and-drop Kanban cards, kanban/task
// columns, file upload dropzones, or range sliders.
//3. Rich Editors & Data Grids: Right-click context menus in tables/files,
// double-clicking rows/items to edit, or Shift/Ctrl multi-select actions.
//
//POSSIBLE CASES HANDLED BY THE ACTIONS CLASS:
//- Mouse Hover:        actions.moveToElement(target).perform();
//- Click & Hold / Release: actions.clickAndHold(src).moveToElement(dst).release().perform();
//- Drag and Drop:      actions.dragAndDrop(source, target).perform();
//- Double Click:       actions.doubleClick(element).perform();
//- Right Click (Context):actions.contextClick(element).perform();
//- Keyboard Modifiers: actions.keyDown(Keys.SHIFT).sendKeys("abc").keyUp(Keys.SHIFT).perform();
//- Scroll to Element:  actions.scrollToElement(element).perform();
//=========================================================================

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ClassAction {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.engineerdiaries.com/selenium");

		driver.manage().window().maximize();

		Thread.sleep(2000);
		
//		WHAT is the concept of this program?
//				 * - This program automates uploading a local file onto a web page in Selenium
//				 *   by locating an HTML <input type="file"> element and passing the full,
//				 *   exact file path directly into it using WebElement.sendKeys().
//				 * - It is NOT part of the Selenium Actions class, because Actions is for
//				 *   simulating mouse and keyboard gestures (hover, right-click, drag-and-drop,
//				 *   key combinations) inside the browser, not file uploads.
//				 *
//				 * WHY is it used?
//				 * - Clicking a "Choose File" button opens a native operating system (Windows/Mac)
//				 *   file dialog window, which sits outside the browser DOM and cannot be
//				 *   controlled reliably by Selenium WebDriver.
//				 * - Sending the full file path directly to <input type="file"> attaches the
//				 *   file cleanly without opening the OS dialog, making tests faster and less
//				 *   flaky.
//				 *
//				 * HOW is it used?
//				 * - Step 1: Launch WebDriver and open the target web page.
//				 * - Step 2: Locate the <input type="file"> element using a locator (such as
//				 *   By.id("file-upload") or By.cssSelector("input[type='file']")).
//				 *   Do NOT click the file input first, as clicking opens the OS dialog.
//				 * - Step 3: Call sendKeys(absoluteFilePath) with the full path of an existing
//				 *   file on the machine running the browser.
//				 * - Step 4: Click the form's Submit/Upload button if the page requires
//				 *   explicit submission.
//				 *
//				 * WHERE would it be implemented in a real-world scenario?
//				 * - Uploading a CSV or Excel bulk-import sheet (like the zephyr.csv test case
//				 *   shown on screen) into a test management, reporting, or admin portal.
//				 * - Uploading a resume/CV (PDF/DOCX) on a job application form, a profile
//				 *   avatar image on a user settings page, or supporting documents/invoices in
//				 *   an enterprise web workflow.
		
		driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[17]/div/div/button")).sendKeys("C:\\Users\\hp\\Downloads\\upload_948fcbc4-72dd-4954-9a60-bcb367d68ddc (1).docx");

		Actions act = new Actions(driver);

		WebElement textArea = driver.findElement(By.tagName("textarea"));

		// Case 1: Using .build() separately to create a reusable Action object
		// .build() compiles all chained steps (keyDown -> sendKeys -> keyUp) into one
		// Action object WITHOUT executing them yet.

		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).build().perform();

		Thread.sleep(2000);

		WebElement hovermodal = driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[11]/div/div"));

		act.moveToElement(hovermodal).perform();

		WebElement rightclickmodal = driver
				.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[12]/div/div"));

		act.contextClick(rightclickmodal).perform();

		WebElement doubleclick = driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[13]/div/div"));

		act.doubleClick(doubleclick).perform();

		WebElement dragelem = driver.findElement(By.xpath("//*[@id=\"draggable\"]"));
		WebElement dropElem = driver
				.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[15]/div/div/div[2]"));

		act.dragAndDrop(dragelem, dropElem).perform();

		Thread.sleep(1000);

		act.keyDown(Keys.SHIFT).perform();
		textArea.sendKeys("helloIAMCoDiNg");
		act.keyUp(Keys.SHIFT).perform();
		textArea.sendKeys("BBYE");

		Thread.sleep(1000);

		//Case 2: Calling .perform() directly (most common in everyday test scripts)
		//.perform() internally calls .build() first and then runs the action chain,
		//so writing .build().perform() is optional when no separate Action reference is needed

		act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).perform();
		Thread.sleep(2000);
		
		
		driver.switchTo().newWindow(WindowType.WINDOW);

		//		TakesScreenshot ts = (TakesScreenshot) driver;
		//        File source = ts.getScreenshotAs(OutputType.FILE);
		//        File destination = new File("C:\\Users\\hp\\eclipse-workspace\\simpleprogram\\Screenshot");
		//        destination.getParentFile().mkdirs(); // Ensures folder exists
		//        FileHandler.copy(source, destination);

		driver.quit();

	}

}
