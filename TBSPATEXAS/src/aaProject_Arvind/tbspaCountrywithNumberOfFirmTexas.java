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

public class tbspaCountrywithNumberOfFirmTexas {

	public static void main(String[] args) {

		String country[] = { "Murphy", "Corinth", "Rosenberg", "Denison", "Midlothian", "Weslaco", "Orange",
				"Texarkana", "Little Elm", "Nederland", "Sulphur Springs", "Bellaire", "Southlake", "White Settlement",
				"Humble", "Portland", "Ennis", "Balch Springs", "Mercedes", "Kyle", "Seagoville", "Duncanville",
				"Leander", "Donna", "Brenham", "Universal City", "Athens", "Jacinto City", "Paris", "Whitehouse",
				"Lake Jackson", "Port Neches", "Alamo", "Live Oak", "Forney", "Rosenberg", "Seabrook", "Hewitt",
				"Humble", "Royse City", "Mount Pleasant", "Taylor", "Lockhart", "La Marque", "Richmond", "Henderson",
				"Tomball", "Horizon City", "Robinson", "Freeport" };

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000)); // Dynamic Wait
		driver.get("https://www.tsbpa.texas.gov/php/fpl/frmlookup.php");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(10000));

		for (int i = 0; i < country.length; i++) {

			WebElement city = driver.findElement(By.id("frmcity"));
			city.sendKeys(country[i]);
			WebElement submitBtn = driver.findElement(By.name("submit"));
			submitBtn.click();

			try {
				WebElement numberOfFirm = driver
						.findElement(By.xpath("//table[@id=\"frmResultTable\"]/tbody/tr[2]/th"));
				System.out.println(country[i] + " | " + numberOfFirm.getText());
				WebElement BackToSelection = driver.findElement(By.xpath("//input[@name=\"bsubmit\"][1]"));
				BackToSelection.click();

			} catch (Exception e) {
				System.out.println(country[i] + " | " + "No Data");
			}

		}

	}

}
