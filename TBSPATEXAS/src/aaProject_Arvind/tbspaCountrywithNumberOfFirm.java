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

public class tbspaCountrywithNumberOfFirm {

	public static void main(String[] args) {

		String country[] = { "Alabama", "Alaska", "Arizona", "Arkansas", "ARMED FORCES, AMERICAS (AA)",
				"ARMED FORCES, EUROPE (AE)", "ARMED FORCES, PACIFIC (AP)", "California", "Colorado", "Connecticut",
				"Delaware", "District of Columbia", "Florida", "Georgia", "Hawaii", "Idaho", "Illinois", "Indiana",
				"Iowa", "Kansas", "Kentucky", "Louisiana", "Maine", "Maryland", "Massachusetts", "Michigan",
				"Minnesota", "Mississippi", "Missouri", "Montana", "Nebraska", "Nevada", "New Hampshire", "New Jersey",
				"New Mexico", "New York", "North Carolina", "North Dakota", "Ohio", "Oklahoma", "Oregon",
				"Pennsylvania", "Puerto Rico", "Rhode Island", "South Carolina", "South Dakota", "Tennessee", "Texas",
				"Utah", "Vermont", "Virgin Islands", "Virginia", "Washington", "West Virginia", "Wisconsin",
				"Wyoming" };

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000)); // Dynamic Wait
		driver.get("https://www.tsbpa.texas.gov/php/fpl/frmlookup.php");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(10000));

		for (int i = 0; i < country.length; i++) {

			WebElement dropDownState = driver.findElement(By.id("frmstate"));
			Select selectDropDownState = new Select(dropDownState);
			selectDropDownState.selectByVisibleText(country[i]);
			WebElement submitBtn = driver.findElement(By.name("submit"));
			submitBtn.click();

//			try {
				WebElement numberOfFirm = driver
						.findElement(By.xpath("//table[@id=\"frmResultTable\"]/tbody/tr[2]/th"));
				System.out.println(country[i] + " | " + numberOfFirm.getText());
				WebElement BackToSelection = driver.findElement(By.xpath("//input[@name=\"bsubmit\"][1]"));
				BackToSelection.click();

//			} catch (Exception e) {
				System.out.println(country[i] + " | " + "No Data");
//			}

		}

	}

}
