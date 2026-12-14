package selenium_basics;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * ============================================================================
 * INTERVIEW CHEAT SHEET: HANDLING DYNAMIC WEB TABLES IN SELENIUM
 * ============================================================================
 * 
 * 1. WHAT is this program?
 *    This is a Selenium WebDriver script in Java that locates an HTML <table> 
 *    on a webpage and extracts data from specific columns and rows dynamically 
 *    using XPath expressions and Java loops.
 * 
 * 2. WHY do we use this approach?
 *    Web tables change constantly—rows get added, deleted, or sorted. Hardcoding 
 *    static locators for every single cell fails when data changes. Using 
 *    findElements() with dynamic XPath lets your script read any number of rows 
 *    or columns automatically without breaking.
 * 
 * 3. HOW does it work?
 *    - HTML tables are built with <tr> (Table Row), <th> (Table Header), and 
 *      <td> (Table Data / Cell).
 *    - In XPath, indexing starts at 1 (unlike Java arrays/lists, which start at 0).
 *    - We use driver.findElements() to grab a list of matching cells, then loop 
 *      through them using either an enhanced for-each loop or a standard index loop.
 * 
 * 4. WHERE is this implemented in the real world?
 *    - E-commerce: Verifying order history, cart item prices, and totals.
 *    - Banking/Finance: Validating transaction statements, stock tickers, or ledgers.
 *    - HR/Admin Portals: Searching employee directories, checking user roles, or 
 *      verifying pagination and sorting results.
 * ============================================================================
 */
public class Table_detailslist {

    public static void main(String[] args) throws Exception {

        // Setup WebDriver (Assuming ChromeDriver is configured via Selenium Manager)
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.engineerdiaries.com/selenium");

        driver.manage().window().maximize();
        Thread.sleep(2000);
        
        // ====================================================================
        // SCENARIO 1: EXTRACTING AN ENTIRE COLUMN (4th Column - "REPORT ID")
        // ====================================================================
        // WHAT: Fetches every cell in the 4th column across all rows.
        // WHY:  Useful when you need to verify a single attribute for all records 
        //       (e.g., checking that all Report IDs are between 501 and 510).
        // HOW:  "//tr//td[4]" finds every <tr> (row) and grabs its 4th <td> (cell).
        
        List<WebElement> colList = driver.findElements(By.xpath("//tr//td[4]"));
        
        // Enhanced for-each loop: Best when you just want to read every element 
        // in a list from start to finish without needing the index number.
        for (WebElement data : colList) {
            System.out.print(data.getText() + " "); // Prints: 501 502 503 ... 510
        }
        System.out.println(); // Moves cursor to a new line in the console


        // ====================================================================
        // SCENARIO 2: EXTRACTING A SPECIFIC ROW EXCEPT THE LAST COLUMN
        // ====================================================================
        // WHAT: Fetches all cells from the 5th row, excluding the last column.
        // WHY:  In real apps, the last column often holds action buttons ("Edit", 
        //       "Delete") rather than actual data. Skipping it gives clean record data.
        // HOW:  "//tr[5]//td" targets only the 5th row and collects all its cells.
        
        List<WebElement> row5 = driver.findElements(By.xpath("//tr[5]//td"));
        
        // Standard for-loop: Used here because we need index control.
        // Java Lists are 0-indexed (0, 1, 2, 3 for a size of 4).
        // "i < row5.size() - 1" stops one step early, skipping the final column.
        for (int i = 0; i < row5.size() - 1; i++) {
            System.out.print(row5.get(i).getText() + " "); // Prints: EMP105 Arjun Desai Finance
        }
        System.out.println();


        // ====================================================================
        // SCENARIO 3: DYNAMIC XPATH PARAMETERIZATION (1st Column - "EMPLOYEE ID")
        // ====================================================================
        // WHAT: Loops through the 1st column by building a fresh XPath on every iteration.
        // WHY:  Interviewers love asking how to handle dynamic XPaths. Also, if a 
        //       page refreshes mid-loop, re-finding by XPath avoids StaleElementReferenceException.
        // HOW:  First, we count how many rows exist in column 1. Then we inject 
        //       the loop counter 'i' directly into the XPath string.
        
        List<WebElement>firtColList=driver.findElements(By.xpath("//tr//td[1]"));
		for(int i=1;i<=firtColList.size();i++)
		{
			System.out.println(driver.findElement(By.xpath("//tr["+i+"]//td[1]//td")).getText());
		}
        driver.quit();
    }
}