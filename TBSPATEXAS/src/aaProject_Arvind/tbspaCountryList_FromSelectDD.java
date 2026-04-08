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

public class tbspaCountryList_FromSelectDD {

	public static void main(String[] args) {

		int count = 0, listOfRow = 0;

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000)); // Dynamic Wait
		driver.get("https://www.tsbpa.texas.gov/php/fpl/frmlookup.php");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(10000));

		WebElement dropDownState = driver.findElement(By.id("frmstate"));

		List<WebElement> listOfCountry = driver.findElements(By.xpath("//select[@id=\"frmstate\"]/option"));
		for (int i = 1; i <listOfCountry.size(); i++) {
			System.out.println("\""+listOfCountry.get(i).getText()+"\""+",");
		}

	}

}
