package aaProject_Arvind;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class tbspa_Arizona {

	public static void main(String[] args) {

		int count = 0, listOfRow=0;

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000)); // Dynamic Wait
		driver.get("https://www.tsbpa.texas.gov/php/fpl/frmlookup.php");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(10000));

		do {
			count++;
			WebElement dropDownState = driver.findElement(By.id("frmstate"));
			Select selectDropDownState = new Select(dropDownState);
			selectDropDownState.selectByVisibleText("Arizona");

			WebElement submitBtn = driver.findElement(By.name("submit"));
			submitBtn.click();

			List<WebElement> listOfRows = driver.findElements(By.xpath("//table[@id='results']/tbody/tr"));
			listOfRow = listOfRows.size();
			String xpathData = "//table[@id='results']/tbody/tr[%s]/td[1]";

			String xpathRowData = String.format(xpathData, count);

			WebElement row = driver.findElement(By.xpath(xpathRowData));
			row.click();

			List<WebElement> listOfData = driver
					.findElements(By.xpath("//table[@align=\"center\"][1]/tbody/tr/td[@colspan=\"2\"]"));

			for (WebElement Data : listOfData) {
				System.out.print(Data.getText() + " | ");

			}
			System.out.println();

			WebElement BackToSelection = driver.findElement(By.xpath("//input[@name=\"bsubmit\"][1]"));
			BackToSelection.click();

		} while (count < listOfRow);

	}

}
