package Generic_Utilities;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class File_Utility {
	public static String getProperty(String key) {
	
		FileInputStream fis = null;
		try { 
			fis = new FileInputStream("./src/main/resources/commonData.Properties");
		}
		catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		Properties property = new Properties();
		try {
			property.load(fis);
		}
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return property.getProperty(key);
	}
	
	
	public static String getSingleDataFromExcel(String sheetName, int rowNum, int cellNum) {
		FileInputStream fis = null; 
		Workbook book = null;
		try {
			fis = new FileInputStream("./src/test/resources/testScriptData.xlsx");
		}
		catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		try {
			book = WorkbookFactory.create(fis);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		Sheet sheet = book.getSheet(sheetName);
		Row row = sheet.getRow(rowNum); 
		Cell cell = row.getCell(cellNum);
		return cell.toString();
	}


	public static String[][] getMultipleDataFromExcel(String sheetName) {
		FileInputStream fis = null;
		Workbook book = null;
		try {
			fis = new FileInputStream("./src/test/resources/testScriptData.xlsx");
		} 
		catch (FileNotFoundException e) {
			e.printStackTrace();
		}
			try { 
				book = WorkbookFactory.create(fis);
			} 
			catch (Exception e) {
				e.printStackTrace();
			}
			int rowNum = getNumberOfRows(sheetName);
			int cellNum = getNumberofCells(sheetName);

			String[][] data = new String[rowNum-1][cellNum];

			for (int i=1; i < rowNum; i++) {
				for (int j=0; j < cellNum; j++) {
					data[i - 1][j] = book.getSheet(sheetName).getRow(i).getCell(j).toString();
				}
			}
			return data;
		}
		
	
		public static int getNumberOfRows(String sheetName) {
			FileInputStream fis = null;
			Workbook book = null;
			try { 
				fis = new FileInputStream("./src/test/resources/testScriptData.xlsx");
			}
			catch (FileNotFoundException e) {
				e.printStackTrace();
			}
			try {
				book = WorkbookFactory.create(fis);
			} 
			catch (Exception e) {
				e.printStackTrace();
			}
			return book.getSheet(sheetName).getPhysicalNumberOfRows();
		}


		public static int getNumberofCells(String sheetName) {
			FileInputStream fis = null;
			Workbook book = null;
			try {
				fis = new FileInputStream("./src/test/resources/testScriptData.xlsx");
			} 
			catch (FileNotFoundException e) {
				e.printStackTrace();
			}
			try {
				book = WorkbookFactory.create(fis);
			}
			catch (Exception e) {
				e.printStackTrace();
			}
			return book.getSheet(sheetName).getRow(0).getPhysicalNumberOfCells();
		}
}
