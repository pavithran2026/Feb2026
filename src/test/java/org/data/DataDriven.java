package org.data;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataDriven {

	public static void main(String[] args) throws IOException {
		
		File f = new File("C:\\Users\\Pavithran Selvam\\eclipse-workspace\\FrameWorkSetup\\Excel\\Book1.xlsx");
        
		// To read a file
		FileInputStream fis = new FileInputStream(f);
		
		//To read exact fileformat 
		Workbook w = new XSSFWorkbook(fis);
		
		// to get sheet from Workbook interface
		Sheet sheet1 = w.getSheet("Sheet1");
		
		for (int i = 0; i < sheet1.getPhysicalNumberOfRows(); i++) {
			
			Row row = sheet1.getRow(i);
			
			for (int j = 0; j <row.getPhysicalNumberOfCells() ; j++) {
				
				Cell cell = row.getCell(j);
				System.out.println(cell);
			}
			
			
		}
	}

}
