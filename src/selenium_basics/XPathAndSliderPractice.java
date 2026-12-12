package selenium_basics;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XPathAndSliderPractice {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.engineerdiaries.com/selenium");
		driver.manage().window().maximize();
		
		Thread.sleep(2000);
		
		WebElement rangeDisplay = driver.findElement(By.xpath("//*[@id=\"root\"]/div[4]/div/div/section[9]/div/div/div[1]"));
		
		System.out.println("Before sliding: " + rangeDisplay.getText());
		
		WebElement leftThumb = driver.findElement(By.className("thumb-left"));
        WebElement rightThumb = driver.findElement(By.className("thumb-right"));
        
        for(int i=0 ; i<5; i++)
        {
        	leftThumb.sendKeys(Keys.ARROW_RIGHT);
            rightThumb.sendKeys(Keys.ARROW_LEFT);
            Thread.sleep(200);
        }
        System.out.println("After sliding: " + rangeDisplay.getText());
        
        // 2. RELATIVE XPATH METHODS (@attr, contains, starts-with, text)
        WebElement inputBox = driver.findElement(By.xpath("//input[@id='input_text']"));
        inputBox.clear();
        inputBox.sendKeys("Testing Relative XPath");

        WebElement textBox = driver.findElement(By.xpath("//textarea[contains(@placeholder, 'sample text box')]"));
        textBox.sendKeys("Located using contains()");

        List<WebElement> hiddenInputs = driver.findElements(By.xpath("//input[starts-with(@id, 'hiddenInput')]"));
        System.out.println("Hidden inputs found via starts-with(): " + hiddenInputs.size());

        WebElement sliderHeading = driver.findElement(By.xpath("//h3[text()='Range Slider']"));
        System.out.println("Heading visible: " + sliderHeading.isDisplayed());

        // 3. 1-BASED INDEXING & DOM AXES (parent, ancestor)
        // Parentheses force global indexing across all matching checkboxes
        WebElement secondCheckbox = driver.findElement(By.xpath("(//input[@name='programmingLang'])[2]"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", secondCheckbox);
        secondCheckbox.click();

        // parent:: moves up exactly 1 tag
        WebElement javaWrapper = driver.findElement(By.xpath("//input[@value='java']/parent::div"));
        System.out.println("Parent div text: " + javaWrapper.getText());

        // ancestor:: jumps up multiple levels to the enclosing <section>
        WebElement languageSection = driver.findElement(By.xpath("//input[@value='java']/ancestor::section"));
        System.out.println("Ancestor section displayed: " + languageSection.isDisplayed());
        
        
        WebElement GenderSection = driver.findElement(By.xpath("//input[@value='female']/parent::div"));
        System.out.println("The Geneder selected: "+ GenderSection.getTagName());
        GenderSection.click();
        
        
        WebElement DragBUtton = driver.findElement(By.xpath("//*[@id=\"draggable\"]"));
        System.out.println("DragButton = "+DragBUtton.getText());
        
        
     // =========================================================================
        // Q3: starts-with() — Locating Multiple Dynamic Elements (Target: 10 of 10)
        // =========================================================================
        // WHAT: An XPath function that matches elements whose attribute begins with a fixed prefix.
        // WHY:  Real apps append dynamic IDs (e.g., report-link-501, 502). Exact matching fails when IDs change.
        // HOW:  Use //tag[starts-with(@attribute, 'fixed-prefix')] with findElements() to return a List.
        // REAL-WORLD: Grabbing all order IDs, invoice links, or product cards on an e-commerce search page.
        List<WebElement> reportLinks = driver.findElements(By.xpath("//a[starts-with(@data-testid, 'report-link-')]"));
        System.out.println("Q3 - Total Report Links found: " + reportLinks.size()); // Expected: 10

        // =========================================================================
        // Q4: 1-Based Indexing — Selecting by Position Without text() (Target: 1 of 1)
        // =========================================================================
        // WHAT: Wrapping an XPath in parentheses () and appending [N] to pick the Nth match (starts at 1, not 0).
        // WHY:  Without parentheses, //button[3] looks for the 3rd button inside EVERY parent container.
        //       Scoping to the <section> first prevents the index from breaking if buttons are added elsewhere.
        // HOW:  (//container//targetTag)[position]
        // REAL-WORLD: Selecting the 3rd item in a carousel, or clicking the 2nd "Add to Cart" button in a widget.
        WebElement openFacebookBtn = driver.findElement(By.xpath("(//section[contains(., 'Open in New Tab')]//button)[3]"));
        System.out.println("Q4 - 3rd Button Text: " + openFacebookBtn.getText()); // Expected: Open Facebook

        // =========================================================================
        // Q5: parent:: / ancestor:: Axis — Navigating Up the DOM (Target: 1 of 1)
        // =========================================================================
        // WHAT: XPath axes that traverse upward from a known child element to its enclosing container.
        // WHY:  Table rows (<tr>) rarely have meaningful unique text, but a cell (<td>) inside them does.
        //       parent:: moves up exactly 1 tag; ancestor:: jumps up multiple levels to any matching wrapper.
        // HOW:  //childTag[condition]/parent::targetTag  (or /ancestor::targetTag for deeper jumps)
        // REAL-WORLD: Finding a specific user's row in an admin table so you can click their "Edit" or "Delete" button.
        WebElement priyaRow = driver.findElement(By.xpath("//td[text()='Priya Patel']/parent::tr"));
        System.out.println("Q5 - Priya's Full Row Data: " + priyaRow.getText()); // Expected: EMP102 Priya Patel Marketing 502
        
        
        
        driver.quit();

	}

}
