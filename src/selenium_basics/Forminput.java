package selenium_basics;

import java.util.List;

/*
 * ============================================================================
 * INTERVIEW CHEAT SHEET: AUTOMATING TEXT INPUT FIELDS IN SELENIUM WEBDRIVER
 * ============================================================================
 *
 * 1. WHAT is the concept of this program?
 *    - This program demonstrates basic web form automation using Selenium WebDriver 
 *      in Java. Specifically, it launches a Chrome browser, navigates to a target 
 *      webpage, locates an HTML text input box using its unique ID, clears any 
 *      existing default text, and types new text into it.
 *
 * 2. WHY is this used?
 *    - Manual testing of web forms (like login screens, registration pages, or 
 *      search bars) is repetitive, slow, and prone to human error. Automation 
 *      allows QA engineers to repeatedly test user input scenarios—such as valid 
 *      data, invalid data, boundary values, and empty fields—quickly and reliably.
 *    - Calling `.clear()` before `.sendKeys()` ensures that pre-populated placeholder 
 *      values or leftover text do not corrupt the new test data being entered.
 *
 * 3. HOW is it used?
 *    - Step 1: Instantiate `ChromeDriver` to start a browser session.
 *    - Step 2: Maximize the browser window so all UI elements are visible and 
 *      interactable without responsive layout hiding them.
 *    - Step 3: Navigate to the target URL using `driver.get()`.
 *    - Step 4: Locate the target field on the Document Object Model (DOM) using 
 *      `driver.findElement(By.id("..."))` and store it in a `WebElement` object.
 *    - Step 5: Perform user actions on that object using `.clear()` to wipe the 
 *      field and `.sendKeys("...")` to simulate keyboard typing.
 *
 * 4. WHERE would this be implemented in a real-world scenario?
 *    - E-commerce Checkout Flows: Automating shipping address, billing details, 
 *      and promo code entry.
 *    - Banking & Finance Portals: Testing login credentials, fund transfer amounts, 
 *      and payee search fields.
 *    - SaaS & CRM Applications: Creating new user profiles, updating customer 
 *      records, and verifying form validation error messages.
 *
 * ============================================================================
 */
// WHAT: Imports the 'By' class from Selenium.
// WHY: Provides the locator strategies (id, name, xpath, cssSelector) used to find elements on a webpage.
import org.openqa.selenium.By;

// WHAT: Imports the 'WebElement' interface from Selenium.
// WHY: Represents an HTML element (like a button, link, or text box) so we can store it in a variable and interact with it.
import org.openqa.selenium.WebElement;

// WHAT: Imports all classes inside the 'chrome' package (specifically ChromeDriver).
// WHY: Allows Selenium to communicate with and control the Google Chrome browser.
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.support.ui.Select;

public class Forminput {

	// WHAT: The main method—the entry point where Java starts executing the
	// program.
	// WHY: 'throws Exception' is added here to handle potential interruptions
	// caused by Thread.sleep().
	// INTERVIEW TIP: In real-world frameworks, we use TestNG (@Test) instead of a
	// main() method,
	// and Explicit Waits (WebDriverWait) instead of Thread.sleep().
	public static void main(String[] args) throws Exception {

		// WHAT: Launches a brand-new instance of the Google Chrome browser.
		// WHY: WebDriver needs an active browser session to execute commands against.
		// HOW: ChromeDriver acts as a bridge between your Java code and the Chrome
		// browser.
		ChromeDriver driver = new ChromeDriver();

		// WHAT: Pauses code execution for 2,000 milliseconds (2 seconds).
		// WHY: Gives the browser a brief moment to finish initializing before
		// maximizing.
		// INTERVIEW TIP: Thread.sleep() is a "hard/static wait." Mention in interviews
		// that it slows down
		// test suites and should be replaced by Implicit or Explicit Waits in
		// production code.
		Thread.sleep(2000);

		// WHAT: Maximizes the browser window to full screen.
		// WHY: Many websites use responsive design that hides or overlaps elements on
		// smaller windows,
		// which can cause 'ElementNotInteractableException' errors during test runs.
		driver.manage().window().maximize();

		// Pauses for 2 seconds after maximizing the window.
		Thread.sleep(2000);

		// WHAT: Navigates the browser to the specified web address and waits for the
		// page to load.
		// WHY: Opens the Application Under Test (AUT) so we can interact with its form
		// elements.
		// WHERE: Used at the start of almost every UI test case to load the login or
		// landing page.
		driver.get("https://www.engineerdiaries.com/selenium");

		// Pauses for 5 seconds to ensure all dynamic elements on the webpage have
		// finished rendering.
		Thread.sleep(5000);
		
//		Finds the dropdown element on the webpage using its unique 'id' attribute ("country") 
		// and stores a reference to that HTML <select> tag in the 'countryTag' WebElement variable.
		WebElement countryTag = driver.findElement(By.id("country"));

		// Line 19: Creates a new 'Select' helper object by passing the 'countryTag' WebElement into it.
		// This unlocks dropdown-specific methods (like selectByVisibleText, selectByValue, getOptions) 
		// that a regular WebElement does not have.
		Select countrySelect = new Select(countryTag);
		countrySelect.selectByValue("china");
		Thread.sleep(2000);
		
		countrySelect.selectByVisibleText("France");
		Thread.sleep(2000);
		
		countrySelect.selectByIndex(14);
		Thread.sleep(1000);

		// Line 20 (Blank in original code - action required here to actually pick a value):
		// Example: countrySelect.selectByVisibleText("India");

		// WHAT: Finds all web elements with name="gender" and stores them in a
		// List<WebElement> called `genderList`.
		// WHY: Multiple options (like radio buttons) often share the same `name`
		// attribute, and findElements() returns a list of all matches instead of
		// failing immediately if none exist.
		// HOW: Pass `By.name("gender")` to `driver.findElements(...)` and assign it to
		// `List<WebElement>`.
		// WHERE: Used on sign-up, profile, or survey forms with grouped radio buttons
		// or checkboxes sharing a `name`.
		List<WebElement> genderList = driver.findElements(By.name("gender"));

		// WHAT: Selects the second element in `genderList` (index 1) and clicks it.
		// WHY: Automates choosing a specific option from a group of matching elements
		// on the screen.
		// HOW: Use `.get(1)` on the List (0-based indexing means 1 is the second item)
		// and call `.click()`.
		// WHERE: Selecting a specific radio option in forms or checkout screens; in
		// interviews, note that verifying list size/visibility avoids
		// IndexOutOfBoundsException.
		genderList.get(1).click();
		
		List<WebElement> languagelist = driver.findElements(By.name("programmingLang"));

		languagelist.get(0).click();

		languagelist.get(3).click();

		Thread.sleep(2000);

		// WHAT: Finds the text box on the webpage whose HTML attribute is
		// id="input_text" and saves it in 'inputBox'.
		// WHY: 'By.id()' is the fastest and most reliable locator strategy in Selenium
		// because IDs are unique per page.
		// HOW: Storing it as a 'WebElement' allows us to reuse the reference multiple
		// times without searching the DOM again.
		WebElement inputBox = driver.findElement(By.id("input_text"));

		// WHAT: Deletes any existing or default text inside the text box.
		// WHY: If a form field already has text (e.g., "Enter name here"), calling
		// sendKeys() directly
		// would append your text to the end of it rather than replacing it.
		inputBox.clear();

		// Pauses for 2 seconds so you can visually observe the cleared field during
		// execution.
		Thread.sleep(2000);

		// WHAT: Simulates a user typing the string "GSIT" into the located text box.
		// WHY: Tests whether the input field properly accepts keyboard characters.
		// WHERE: Used anywhere data entry is required—usernames, passwords, search
		// queries, or addresses.
		inputBox.sendKeys("GSIT");

		// INTERVIEW BONUS TIP: Always mention `driver.quit();` at the end of a script.
		// Even though it isn't in the original snippet, interviewers love hearing that
		// you close the
		// browser session and free up system memory after a test finishes.

		driver.quit();
	}
}

/*
 * ============================================================================
 * PLAIN-ENGLISH INTERVIEW ANSWER: WHY ChromeDriver INSTEAD OF WebDriver?
 * ============================================================================
 *
 * SHORT ANSWER FOR THE INTERVIEW: "In a basic script like this, writing
 * `ChromeDriver driver = new ChromeDriver()` works fine because we are only
 * testing on Chrome. However, in a real-world framework, `WebDriver driver =
 * new ChromeDriver()` is better because `WebDriver` is an interface. Using
 * `WebDriver` lets us switch browsers—like Chrome, Firefox, or Edge—using the
 * same `driver` variable without rewriting our test code. I would only use
 * `ChromeDriver` directly if I specifically needed Chrome-only features like
 * Chrome DevTools commands."
 *
 * KEY POINTS TO MENTION IF ASKED FOLLOW-UPS: - `WebDriver` is an interface (a
 * set of rules/methods for controlling a browser). - `ChromeDriver` is a class
 * that implements those rules for Google Chrome. - `WebDriver driver = new
 * ChromeDriver()` uses upcasting (runtime polymorphism) for cross-browser
 * testing. - `ChromeDriver driver = new ChromeDriver()` ties the reference
 * strictly to Chrome, so assigning `new FirefoxDriver()` later will give a
 * compile error.
 *
 * ============================================================================
 */

// Plain English: This creates a new Chrome browser session and stores it in a variable named `driver`.
// Interview line: "Here `driver` is typed as `ChromeDriver`, so it only works with Chrome in this simple demo,
// whereas in real projects I prefer `WebDriver driver = new ChromeDriver()` for cross-browser flexibility."
//ChromeDriver driver = new ChromeDriver();