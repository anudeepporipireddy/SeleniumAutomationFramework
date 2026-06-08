package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

	public static Object[][] getExcelData() throws IOException {
		
		FileInputStream file = new FileInputStream("testdata.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheetAt(0);
		int rows = sheet.getLastRowNum();
		Object [][] data = new Object [rows][2];
		for(int i=1; i<=rows; i++) {
			data[i-1][0] = sheet.getRow(i).getCell(0).getStringCellValue();
			data [i-1][1]= sheet.getRow(i).getCell(1).getStringCellValue();
					
		}
		workbook.close();
		return data;
		
		// TODO Auto-generated method stub
		

	}

}
