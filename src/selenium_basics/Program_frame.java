package selenium_basics;

/*
 * ============================================================================
 * INTERVIEW CONCEPT: HANDLING IFRAMES IN SELENIUM WEBDRIVER
 * ============================================================================
 *
 * 1. WHAT IS THE CONCEPT?
 *    An HTML '<iframe>' (inline frame) embeds a separate HTML document inside
 *    the main webpage. In Selenium, WebDriver only sees the top-level page by
 *    default—it cannot directly find or interact with elements inside an
 *    <iframe> until you explicitly switch WebDriver's focus into that frame.
 *
 * 2. WHY IS IT USED?
 *    Web applications use iframes to isolate third-party or embedded content
 *    so its styles, scripts, or DOM IDs do not collide with the parent page.
 *    In test automation, switching into the frame is mandatory before
 *    interacting with elements inside it; otherwise, findElement() fails with
 *    NoSuchElementException because the target element lives in a different
 *    browsing context. (Also note: hardcoded Thread.sleep() calls are shown
 *    here from the class sample, though Explicit Waits are preferred in real
 *    test suites.)
 *
 * 3. HOW IS IT USED?
 *    - Locate the frame element using driver.findElement(By.tagName("iframe"))
 *      (or by ID/name/index).
 *    - Switch focus into it using driver.switchTo().frame(frame1).
 *    - Perform element actions inside the frame, such as
 *      driver.findElement(By.name("username")).sendKeys("GSIT").
 *    - When finished inside the frame, switch back to the main page using
 *      driver.switchTo().defaultContent() (or parentFrame() for nested frames).
 *
 * 4. WHERE IS IT IMPLEMENTED IN THE REAL WORLD?
 *    Any web page that embeds external or isolated widgets inside a frame:
 *    - Payment gateways and card-entry forms on e-commerce checkout pages.
 *    - Embedded login widgets, CAPTCHA challenges, or chat support popups.
 *    - Third-party maps, video players, or analytics/form widgets embedded
 *      inside portals and dashboards.
 * ============================================================================
 */

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Program_frame {

	public static void main(String[] args) throws Exception {
		// Launch a new Chrome browser session controlled by Selenium WebDriver.
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(2000);

		// Maximize the browser window so elements are less likely to be hidden or clipped.
		driver.manage().window().maximize();
		Thread.sleep(2000);

		// Navigate to the target practice page containing an iframe.
		driver.get("https://www.engineerdiaries.com/selenium");
		Thread.sleep(5000);

		// Locate the first <iframe> element on the current page DOM.
		WebElement frame1 = driver.findElement(By.tagName("iframe"));

		// Shift WebDriver's context from the main document into frame1 so elements inside it become reachable.
		driver.switchTo().frame(frame1);

		// Now inside frame1, locate the input with name="username" and type "GSIT".
		driver.findElement(By.name("username")).sendKeys("GSIT");
		
		driver.switchTo().defaultContent(); // To switch back to the page deafultContent
		
		/*
		 * ============================================================================
		 * INTERVIEW CONCEPT: NESTED / INNER IFRAMES IN SELENIUM WEBDRIVER
		 * ============================================================================
		 *
		 * WHAT:
		 *   Handling an <iframe> that is nested inside another parent <iframe> (for
		 *   example, an inner frame inside an outer frame).
		 *
		 * WHY:
		 *   WebDriver can only interact with elements inside the currently active frame
		 *   context. An element inside an inner frame is not visible from the main
		 *   page or even from the outer frame until you switch into the inner frame
		 *   itself.
		 *
		 * HOW:
		 *   Step into the outer frame first (driver.switchTo().frame(outerFrame)),
		 *   then step into the inner frame (driver.switchTo().frame(innerFrame)).
		 *   After working inside the inner frame, use parentFrame() to return to the
		 *   immediate parent frame or defaultContent() to return to the main page.
		 *
		 * WHERE:
		 *   Layered web apps such as enterprise dashboards, embedded checkout/payment
		 *   sub-widgets inside partner containers, or nested document/editor panes.
		 * ============================================================================
		 */

		// Switch context into the outer/parent frame first.
		WebElement outerFrame = driver.findElement(By.id("outer"));
		driver.switchTo().frame(outerFrame);

		// Now inside the outer frame, locate and switch into the inner/child frame.
		WebElement innerFrame = driver.findElement(By.id("inner"));
		driver.switchTo().frame(innerFrame);

		// Perform actions on elements inside the inner frame.
		driver.findElement(By.tagName("input")).sendKeys("Hello");

		// Step back one level to the outer frame (or use defaultContent() for root).
		driver.switchTo().parentFrame();
		
		driver.findElement(By.id("input1")).sendKeys("Bye");
		
		driver.switchTo().defaultContent();
		
		WebElement countryTag = driver.findElement(By.id("country"));

		// Creates a new 'Select' helper object by passing the 'countryTag' WebElement into it.
		// This unlocks dropdown-specific methods (like selectByVisibleText, selectByValue, getOptions) 
		// that a regular WebElement does not have.
		Select countrySelect = new Select(countryTag);
		countrySelect.selectByValue("china");
		Thread.sleep(2000);
		
		countrySelect.selectByVisibleText("France");
		Thread.sleep(2000);
		
		countrySelect.selectByIndex(14);
		Thread.sleep(1000);
		
		driver.quit();
	}
}