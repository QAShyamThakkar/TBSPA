package aaProject_Arvind;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

// Count1 =  Total of 869 - do me jitna jaye, utta+ krega
// Count2 =  list of row in particular country, if list of row finished then condition will trigger to change country in 'if' at line 42
// Count3 =  Count of country

public class tbspaAdvance {

	public static void main(String[] args) {

		int count1 = 0, count2 = 0, count3 = -1, listOfRow = 0;

		String country[] = { "Alabama", "Alaska", "Arizona", "Arkansas", "ARMED FORCES, EUROPE (AE)", "California",
				"Colorado", "Connecticut", "District of Columbia", "Florida", "Georgia", "Hawaii", "Idaho", "Illinois",
				"Indiana", "Iowa", "Kansas", "Kentucky", "Louisiana", "Maine", "Maryland", "Massachusetts", "Michigan",
				"Minnesota", "Mississippi", "Missouri", "Montana", "Nebraska", "Nevada", "New Hampshire", "New Jersey",
				"New Mexico", "New York", "North Carolina", "North Dakota", "Ohio", "Oklahoma", "Oregon",
				"Pennsylvania", "Puerto Rico", "Rhode Island", "South Carolina", "South Dakota", "Tennessee", "Utah",
				"Vermont", "Virginia", "Washington", "West Virginia", "Wisconsin", "Wyoming" };

		WebDriver driver = new ChromeDriver();
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000)); // Dynamic Wait
		driver.get("https://www.tsbpa.texas.gov/php/fpl/frmlookup.php");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(10000));

		do {
			count1++;
			count2++; //here it will become more that listOFRow and changing row
			
			if (count2>listOfRow) {
				count2=1;
				count3++;
				WebElement dropDownState = driver.findElement(By.id("frmstate"));
				Select selectDropDownState = new Select(dropDownState);
				selectDropDownState.selectByVisibleText(country[count3]);
			}else {
				WebElement dropDownState = driver.findElement(By.id("frmstate"));
				Select selectDropDownState = new Select(dropDownState);
				selectDropDownState.selectByVisibleText(country[count3]);
			}

			WebElement submitBtn = driver.findElement(By.name("submit"));
			submitBtn.click();

			List<WebElement> listOfRows = driver.findElements(By.xpath("//table[@id='results']/tbody/tr"));
			listOfRow = listOfRows.size();
			String xpathData = "//table[@id='results']/tbody/tr[%s]/td[1]";

			String xpathRowData = String.format(xpathData, count2);

			WebElement row = driver.findElement(By.xpath(xpathRowData));
			row.click();

			List<WebElement> listOfData = driver
					.findElements(By.xpath("//table[@align=\"center\"][1]/tbody/tr/td[@colspan=\"2\"]"));

			System.out.print(count1 + "|"+country[count3]+"|");
			for (WebElement Data : listOfData) {
				System.out.print(Data.getText() + "|");

			}
			System.out.print("Count1 = "+ count1+"Count2 = "+count2+"Count3 = "+count3);
			System.out.println();

			WebElement BackToSelection = driver.findElement(By.xpath("//input[@name=\"bsubmit\"][1]"));
			BackToSelection.click();

		} while (count1 <=260);

	}

}
