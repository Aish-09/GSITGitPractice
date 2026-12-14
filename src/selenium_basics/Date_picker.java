package selenium_basics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Date_picker {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://www.oyorooms.com/?utm_source=google&utm_medium=cpc&utm_device=c&utm_campaign=India_SEM_Brand_generic&utm_campaignid=1701551904&utm_adgroup=143959616297&utm_content=751298002022&utm_keyword=oyo+rooms&gad_source=1&gad_campaignid=1701551904&gbraid=0AAAAADj-OgT5Dxyr-NN0sClr24DDdjmI4&gclid=Cj0KCQiAofnYBhCxARIsANRuMWsRyKeEG6Vn0BHvj72CrgaQ9Q4e3Z9U-g1GKDPo_yoFNO_GRrJtcggaAlDfEALw_wcB");
		Thread.sleep(850);

		WebElement datapicker = driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[3]/div/div/div[3]/div[3]/div[2]/div/div[1]/div[3]/div/div"));
		datapicker.click();

		for (int i = 0; i <= 2; i++) { 
			WebElement arrow = driver.findElement(By.className("DateRangePicker__PaginationArrow--next"));
			arrow.click();
		}

		Thread.sleep(1000);

		WebElement check_in = driver.findElement(By.xpath(".//span[text()='10']"));
		check_in.click();

		WebElement check_out = driver.findElement(By.xpath(".//span[text()='20']"));
		check_out.click();
		
		Thread.sleep(1000);

//
//
//
//
//		driver.quit();


	}

}
