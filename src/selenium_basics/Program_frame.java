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
	}
}