package aaProject_Arvind;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;
import java.util.List;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

// Count1 =  Total of 869 - do me jitna jaye, utta+ krega
// Count2 =  list of row in particular country, if list of row finished then condition will trigger to change country in 'if' at line 42
// Count3 =  Count of country

public class tbspaAdvanceTexas {

	public static void main(String[] args) throws Exception {

		// Create a new workbook
		XSSFWorkbook workbook = new XSSFWorkbook();

		// Create a new sheet (or get an existing one)
		XSSFSheet sheet = workbook.createSheet("Data Sheet");

		int count1 = 0, count2 = 0, count3 = -1, listOfRow = 0;

		String country[] = { "Irving ", "Amarillo ", "Grand Prairie ", "McKinney ", "Frisco ", "Brownsville ",
				"Pasadena ", "Mesquite ", "Killeen ", "McAllen ", "Carrollton ", "Midland ", "Waco ", "Denton ",
				"Abilene ", "Odessa ", "Beaumont ", "Round Rock ", "Richardson ", "Wichita Falls ", "College Station ",
				"Pearland ", "Lewisville ", "Tyler ", "League City ", "Allen ", "Sugar Land ", "Edinburg ", "Mission ",
				"Longview ", "Bryan ", "Pharr ", "Baytown ", "Missouri City ", "Temple ", "Flower Mound ",
				"New Braunfels ", "North Richland Hills ", "Victoria ", "Harlingen ", "Conroe ", "Cedar Park ",
				"Galveston ", "Georgetown ", "Bedford ", "Pflugerville ", "Mansfield ", "Haltom City ", "Rosenberg ",
				"Keller ", "Bryan ", "Huntsville ", "Coppell ", "Texas City ", "San Angelo ", "Port Arthur ",
				"League City ", "La Porte ", "Deer Park ", "Nacogdoches ", "Rosenberg ", "Copperas Cove ", "Weslaco ",
				"Pharr ", "San Marcos ", "Euless ", "Temple ", "Rowlett ", "Terrell ", "Burleson ", "San Juan ",
				"Schertz ", "North Richland Hills ", "Lancaster ", "Kerrville ", "Weatherford ", "Belton ",
				"Friendswood ", "Cedar Hill ", "Alvin ", "Gatesville ", "Sachse ", "Benbrook ", "Eagle Pass ",
				"Victoria ", "Forney ", "Greenville ", "Murphy ", "Corinth ", "Rosenberg ", "Denison ", "Midlothian ",
				"Weslaco ", "Orange ", "Texarkana ", "Little Elm ", "Nederland ", "Sulphur Springs ", "Bellaire ",
				"Southlake ", "Humble ", "Portland ", "Ennis ", "Mercedes ", "Kyle ", "Seagoville ", "Duncanville ",
				"Leander ", "Donna ", "Brenham ", "Universal City ", "Athens ", "Paris ", "Whitehouse ",
				"Lake Jackson ", "Port Neches ", "Alamo ", "Live Oak ", "Forney ", "Rosenberg ", "Seabrook ", "Hewitt ",
				"Humble ", "Royse City ", "Mount Pleasant ", "Taylor ", "Lockhart ", "Richmond ", "Henderson ",
				"Tomball ", "Robinson ", };

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(10000)); // Dynamic Wait
		driver.get("https://www.tsbpa.texas.gov/php/fpl/frmlookup.php");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMillis(10000));

		do {
			count1++;
			count2++; // here it will become more that listOFRow and changing row

			if (count2 > listOfRow) {
				count2 = 1;
				count3++;
				WebElement city = driver.findElement(By.id("frmcity"));
				city.sendKeys(country[count3]);

			} else {
				WebElement city = driver.findElement(By.id("frmcity"));
				city.sendKeys(country[count3]);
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

			XSSFRow rowExcel = sheet.createRow(count1); // Row index starts from 0

			for (int i = 0; i < listOfData.size(); i++) {
				XSSFCell cell1 = rowExcel.createCell(i);
				cell1.setCellValue(listOfData.get(i).getText());
			}

			XSSFCell cell2 = rowExcel.createCell(10);
			cell2.setCellValue(count1);
			XSSFCell cell3 = rowExcel.createCell(11);
			cell3.setCellValue(country[count3]);

			String path = "C:\\Users\\khima\\eclipse\\java-2021-09\\eclipse\\new\\TBSPATEXAS\\Data\\Data2.xlsx";
			FileOutputStream outputStream = new FileOutputStream(path);
			workbook.write(outputStream);

			WebElement BackToSelection = driver.findElement(By.xpath("//input[@name=\"bsubmit\"][1]"));
			BackToSelection.click();

		} while (count1 <= 7528);

	}

}
