package selenium_basics;

import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 * ============================================================================
 * INTERVIEW WH BREAKDOWN (PLAIN ENGLISH)
 * ============================================================================
 * WHAT is the concept of this program?
 * - This program automates uploading a local file onto a web page in Selenium
 *   by locating an HTML <input type="file"> element and passing the full,
 *   exact file path directly into it using WebElement.sendKeys().
 * - It is NOT part of the Selenium Actions class, because Actions is for
 *   simulating mouse and keyboard gestures (hover, right-click, drag-and-drop,
 *   key combinations) inside the browser, not file uploads.
 *
 * WHY is it used?
 * - Clicking a "Choose File" button opens a native operating system (Windows/Mac)
 *   file dialog window, which sits outside the browser DOM and cannot be
 *   controlled reliably by Selenium WebDriver.
 * - Sending the full file path directly to <input type="file"> attaches the
 *   file cleanly without opening the OS dialog, making tests faster and less
 *   flaky.
 *
 * HOW is it used?
 * - Step 1: Launch WebDriver and open the target web page.
 * - Step 2: Locate the <input type="file"> element using a locator (such as
 *   By.id("file-upload") or By.cssSelector("input[type='file']")).
 *   Do NOT click the file input first, as clicking opens the OS dialog.
 * - Step 3: Call sendKeys(absoluteFilePath) with the full path of an existing
 *   file on the machine running the browser.
 * - Step 4: Click the form's Submit/Upload button if the page requires
 *   explicit submission.
 *
 * WHERE would it be implemented in a real-world scenario?
 * - Uploading a CSV or Excel bulk-import sheet (like the zephyr.csv test case
 *   shown on screen) into a test management, reporting, or admin portal.
 * - Uploading a resume/CV (PDF/DOCX) on a job application form, a profile
 *   avatar image on a user settings page, or supporting documents/invoices in
 *   an enterprise web workflow.
 * ============================================================================
 */
public class Program_fileupload {

    public static void main(String[] args) {
        // WHAT: Creates a ChromeDriver session to control a Chrome browser window.
        // WHY: WebDriver needs an active browser instance to load the page and find elements.
        // HOW: Instantiate ChromeDriver (in Selenium 4+, Selenium Manager handles driver setup automatically).
        // WHERE: Used at the start of UI test scripts or WebDriver setup methods in a test framework.
        WebDriver driver = new ChromeDriver();

        try {
            // WHAT: Maximizes the browser window to full screen.
            // WHY: Prevents responsive layout hiding or overlapping elements during test execution.
            // HOW: Call driver.manage().window().maximize() right after opening the browser.
            // WHERE: Standard setup step in real-world end-to-end web automation suites.
            driver.manage().window().maximize();

            // WHAT: Navigates the browser to the target URL.
            // WHY: Loads the web page containing the file upload form under test.
            // HOW: Pass the full URL string to driver.get(...).
            // WHERE: Used whenever opening a test environment URL, form page, or portal.
            driver.get("https://www.engineerdiaries.com/selenium");

            // WHAT: Builds a verified absolute file path from a local File reference.
            // WHY: sendKeys() on <input type="file"> expects a valid full file path on the browser host
            //      rather than a relative shortcut or OS dialog interaction.
            // HOW: Point File to the exact file location and pass file.getAbsolutePath().
            // WHERE: Used in real frameworks with test-data folders so scripts find sample CSV/PDF/PNG files reliably.
            File uploadFile = new File("C:\\Users\\hp\\Downloads\\upload_948fcbc4-72dd-4954-9a60-bcb367d68ddc (1).docx");

            // WHAT: Locates the HTML <input type="file"> element on the page.
            // WHY: WebDriver must target the actual file input tag to attach the file via sendKeys().
            // HOW: Use driver.findElement(By.id("file-upload"))—without calling .click() on the input.
            // WHERE: Used on any upload form where the DOM exposes an <input type="file"> element.
            WebElement fileInput = driver.findElement(By.id("file-upload"));

            // WHAT: Sends the absolute file path directly into the <input type="file"> element.
            // WHY: Attaches the file to the browser input without triggering a native OS file-picker popup.
            // HOW: Call fileInput.sendKeys(uploadFile.getAbsolutePath()).
            // WHERE: Used for automated CSV imports, document attachments, and image uploads in real apps.
            fileInput.sendKeys(uploadFile.getAbsolutePath());

            // WHAT: Clicks the Submit/Upload button on the form if one exists.
            // WHY: Selecting a file alone does not always send it to the server until the form is submitted.
            // HOW: Locate the submit control and call .click() (replace "submit-btn" with the actual locator).
            // WHERE: Used in multi-step upload forms, bulk data importers, and profile/document submission flows.
            // driver.findElement(By.id("submit-btn")).click();

        } finally {
            // WHAT: Closes the browser session and cleans up the WebDriver process.
            // WHY: Prevents orphaned browser processes and memory leaks after test completion.
            // HOW: Call driver.quit() inside a finally block (or test teardown hook like @AfterMethod).
            // WHERE: Standard cleanup practice in real-world Selenium test suites and CI/CD pipelines.
            driver.quit();
        }
    }
}