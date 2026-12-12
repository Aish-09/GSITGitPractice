/*
 * WHAT: Locating and clicking an element on a webpage, then switching back to the parent window in Selenium.
 * WHY: Clicks a button on the page and returns WebDriver focus to the original parent window handle.
 * HOW: Captures the parent window handle with getWindowHandle(), clicks the XPath element,
 *      and switches back using driver.switchTo().window(parentWindow).
 * WHERE: Multi-window or multi-tab web UI flows where actions happen and focus must return to the main window.
 */
package selenium_basics;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program_windowHandling {

    public static void main(String[] args) throws Exception {

        // WHAT: Opens a new Google Chrome browser window.
        // WHY: Starts a browser session so Selenium can run UI steps.
        // HOW: Creates a new ChromeDriver instance.
        // WHERE: Start of a Selenium test script in Chrome.
        ChromeDriver driver = new ChromeDriver();

        // WHAT: Pauses execution for 2 seconds.
        // WHY: Gives time to see the browser open during practice runs.
        // HOW: Calls Thread.sleep(2000) in milliseconds.
        // WHERE: Practice scripts or temporary visual checks.
        Thread.sleep(2000);

        // WHAT: Expands the browser window to full screen.
        // WHY: Keeps page controls visible and less likely to be hidden or overlapped.
        // HOW: Calls driver.manage().window().maximize().
        // WHERE: Early browser setup in desktop web automation.
        driver.manage().window().maximize();

        // WHAT: Pauses execution for 2 seconds.
        // WHY: Lets you observe the window maximizing.
        // HOW: Calls Thread.sleep(2000).
        // WHERE: Practice or step-by-step walkthrough scripts.
        Thread.sleep(2000);

        // WHAT: Navigates to the target Selenium practice webpage.
        // WHY: Loads the page containing the element to interact with.
        // HOW: Passes the URL string to driver.get(...).
        // WHERE: Opening the application or test page under test.
        driver.get("https://www.engineerdiaries.com/selenium");

        // WHAT: Pauses execution for 5 seconds.
        // WHY: Waits for the page and elements to finish loading visually.
        // HOW: Calls Thread.sleep(5000).
        // WHERE: Practice runs.
        Thread.sleep(5000);

        // WHAT: Saves the unique window ID of the starting (parent) window.
        // WHY: Needed so Selenium can switch back to this window after interacting elsewhere.
        // HOW: Calls driver.getWindowHandle() and stores the String ID in parentWindow.
        // WHERE: Right before opening a new tab/window or changing window focus.
        String parentWindow = driver.getWindowHandle();

        // WHAT: Finds the button using its full XPath and clicks it.
        // WHY: Triggers the button's action on the page.
        // HOW: Locates the element with By.xpath(...) and calls .click().
        // WHERE: Clicking specific buttons in web forms, toolbars, or pop-up triggers.
        driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[16]/div/div/div/button[1]"))
                .click();
        
        Thread.sleep(2000);

        // WHAT: Switches Selenium's focus back to the original parent window.
        // WHY: Ensures subsequent commands run on the parent window instead of another tab or window.
        // HOW: Passes the saved parentWindow handle to driver.switchTo().window(...).
        // WHERE: Returning control to the main window during multi-window test flows.
        driver.switchTo().window(parentWindow);
        
        driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[16]/div/div/div/button[2]")).click();
        Thread.sleep(2000);
        driver.switchTo().window(parentWindow);
        
        
        driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[16]/div/div/div/button[3]")).click();
        Thread.sleep(2000);
        driver.switchTo().window(parentWindow);
        
     // =========================================================================
     // WHAT IS THE CONCEPT?
     // Window Handling in Selenium WebDriver. When a web action (like clicking a 
     // link or button) opens a new browser tab or popup window, Selenium's focus 
     // stays locked on the original "parent" window until you explicitly tell it 
     // to switch to the new window using its unique ID (Window Handle).
     //
     // WHY IS IT USED?
     // Selenium cannot interact with elements (click, type, read text) on a newly 
     // opened tab or window unless its driver focus is moved there. It is also 
     // used to selectively close specific tabs (like ads or third-party logins) 
     // without killing the entire browser session.
     //
     // WHERE IS IT IMPLEMENTED IN THE REAL WORLD?
     // 1. OAuth / SSO Logins: Clicking "Sign in with Google/Facebook," which opens 
//         a separate authentication popup window.
     // 2. Payment Gateways: Redirects to external bank portals or Razorpay/PayPal 
//         windows during e-commerce checkout.
     // 3. Report Downloads & Previews: Clicking "View Invoice" or "Terms & 
//         Conditions" that opens a PDF or document in a new browser tab.
     // =========================================================================

     // HOW IT IS USED (Step-by-Step Execution):

     // Line 32: Fetches the unique alphanumeric IDs (handles) of ALL currently open 
     // browser tabs/windows. It returns a 'Set<String>' because every window ID 
     // is strictly unique (no duplicates allowed).
     Set<String> windows = driver.getWindowHandles();

     // Line 33: Uses an enhanced for-each loop to iterate through every window ID 
     // stored in the 'windows' Set, one by one.
     for (String win : windows) {

         // Line 35: Pauses execution for 2 seconds (hard wait) so you can visually 
         // observe the switch happening during learning/debugging. 
         // (Interview Tip: Mention that in real frameworks, Explicit Waits are used instead).
         Thread.sleep(2000);

         // Line 36: Moves Selenium's active control/focus from the current window 
         // to whichever window ID ('win') the loop is currently inspecting.
         driver.switchTo().window(win);

         // Line 37: Captures the webpage title (the text shown on the browser tab) 
         // of the newly focused window so we can identify which page we are on.
         String title = driver.getTitle();

         // Line 38: Checks if the captured tab title contains the word "Google" 
         // to verify we found the exact target window we want to act on.
         if (title.contains("Google")) {

             // Line 40: Pauses for 2 seconds before closing so the action is visible.
             Thread.sleep(2000);

             // Line 41: Closes ONLY the currently focused window (the "Google" tab), 
             // leaving the parent window and other open tabs intact. 
             // (Interview Tip: driver.close() closes the active tab; driver.quit() closes ALL tabs).
             driver.close();
         }
     }
        
        
        driver.quit();
        
        
    }
}