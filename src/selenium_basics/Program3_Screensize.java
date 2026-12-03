package selenium_basics;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 * ============================================================================
 * INTERVIEW CHEAT SHEET (WHAT / WHY / HOW / WHERE)
 * ============================================================================
 *
 * WHAT is the concept of this program?
 * - [Certain] It demonstrates browser window state, size, and screen position
 *   control in Selenium WebDriver using `ChromeDriver` and Java.
 * - Specifically, it launches Chrome, opens a URL, and cycles through
 *   maximize, minimize, fullscreen, custom dimensions (`Dimension`), custom
 *   screen coordinates (`Point`), and session teardown (`quit()`).
 *
 * WHY is it used in automation testing?
 * - [Certain] Responsive web apps adapt layouts (menus, grids, modals, charts)
 *   based on viewport width and height. Testing different sizes helps catch
 *   broken layouts, clipped elements, or unexpected scrollbars.
 * - Custom window positioning or sizing can also help reproduce viewport-
 *   specific bugs or inspect how popups/drawers behave near screen edges.
 *
 * HOW does it work step by step?
 * - [Certain] `WebDriver driver = new ChromeDriver();` starts a Chrome session.
 * - `driver.manage().window()` accesses the window management interface.
 * - `maximize()` expands the window to fill available desktop space.
 * - `minimize()` minimizes the window to the taskbar/dock.
 * - `fullscreen()` switches the browser into fullscreen mode (similar to F11).
 * - `setSize(new Dimension(500, 900))` sets width = 500 px and height = 900 px.
 * - `setPosition(new Point(50, 200))` moves the top-left corner of the window
 *   to x = 50 px, y = 200 px on the screen.
 * - `driver.quit()` closes all browser windows and terminates the driver.
 *
 * WHERE is this implemented in real-world scenarios?
 * - [Certain] Responsive layout verification across desktop, tablet-like narrow
 *   widths, and tall viewports; pre-test setup steps where elements only render
 *   properly at a specific window size; and `@AfterMethod` / teardown cleanup.
 * - Interview tip: Avoid `Thread.sleep(...)` in real suites—prefer explicit
 *   waits (`WebDriverWait`) or condition checks rather than fixed sleeps.
 * ============================================================================
 */
public class Program3_Screensize {

    public static void main(String[] args) throws Exception {

        // WHAT: Starts a new Google Chrome browser session controlled by WebDriver.
        // WHY: Provides an automation handle to open pages and manipulate window
        //      geometry in Chrome.
        // HOW: Instantiates `ChromeDriver` and assigns it to `WebDriver`.
        // WHERE: At the start of a test or `@BeforeMethod` hook in Chrome-based
        //        Selenium test suites.
        WebDriver driver = new ChromeDriver();
        Thread.sleep(1000);

        // WHAT: Maximizes the Chrome browser window.
        // WHY: Gives a wide desktop viewport so navigation bars and controls are
        //      less likely to collapse or hide off-screen.
        // HOW: Calls `driver.manage().window().maximize()`.
        // WHERE: Common setup step before interacting with desktop web elements.
        driver.manage().window().maximize();
        Thread.sleep(1000);

        // WHAT: Loads the target web page in the current browser tab.
        // WHY: Provides a real page to observe window size and layout changes on.
        // HOW: Passes the URL string to `driver.get(...)`.
        // WHERE: Entry point of a test flow after browser/window initialization.
        driver.get("https://www.engineerdiaries.com/selenium");
        Thread.sleep(1000);

        // WHAT: Minimizes the browser window.
        // WHY: Tests how the session behaves when the window is minimized away
        //      from active view.
        // HOW: Calls `driver.manage().window().minimize()`.
        // WHERE: Edge-case window state testing or background window checks.
        driver.manage().window().minimize();
        Thread.sleep(1000);

        // WHAT: Switches the browser window into fullscreen mode.
        // WHY: Verifies UI behavior when browser chrome/bars are hidden in
        //      fullscreen viewing mode.
        // HOW: Calls `driver.manage().window().fullscreen()`.
        // WHERE: Media players, presentations, kiosks, or fullscreen UI checks.
        driver.manage().window().fullscreen();
        Thread.sleep(1000);

        // WHAT: Sets a custom width (500 px) and height (900 px) for the window.
        // WHY: Simulates narrower/taller viewports to check responsive wrapping,
        //      mobile/tablet breakpoints, and element visibility.
        // HOW: Passes `new Dimension(500, 900)` into `setSize(...)`.
        // WHERE: Responsive UI testing and reproducing breakpoint-specific bugs.
        driver.manage().window().setSize(new Dimension(500, 900));
        Thread.sleep(1000);

        // WHAT: Moves the browser window to screen coordinates (x = 50, y = 200).
        // WHY: Controls where the window sits on the display (useful when working
        //      with multiple monitors or avoiding overlapping overlays).
        // HOW: Passes `new Point(50, 200)` into `setPosition(...)`.
        // WHERE: Desktop layout/multi-screen setups or custom test environments.
        driver.manage().window().setPosition(new Point(50, 200));
        Thread.sleep(1000);

        // WHAT: Quits the WebDriver session and closes all associated windows.
        // WHY: Releases system memory and stops lingering Chrome/chromedriver
        //      processes after test execution.
        // HOW: Invokes `driver.quit()`.
        // WHERE: Test teardown (`@AfterMethod` / `finally`) in automation suites.
        driver.quit();
    }
}