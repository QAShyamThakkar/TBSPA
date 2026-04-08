package aaProject_Arvind;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteintoExcel {

	public static void WriteExcel(int numberOfRow, int numberOfColumn) throws Exception {
		// Create a new workbook
		XSSFWorkbook workbook = new XSSFWorkbook();

		// Create a new sheet (or get an existing one)
		XSSFSheet sheet = workbook.createSheet("Data Sheet");

		for (int i = 0; i < numberOfRow; i++) {

			XSSFRow row = sheet.createRow(i); // Row index starts from 0

			for (int j = 0; j < numberOfColumn; j++) {

				// Create cells and set values
				XSSFCell cell = row.createCell(numberOfColumn);
				cell.setCellValue("Data in cell 1");
			}
		}

		String path = "C:\\Users\\khima\\eclipse\\java-2021-09\\eclipse\\new\\TBSPATEXAS\\Data\\Data1.xlsx";

		FileOutputStream outputStream = new FileOutputStream(path);
		workbook.write(outputStream);
		outputStream.close();
		workbook.close();

	}

}