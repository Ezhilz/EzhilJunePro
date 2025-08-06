package org.doximo;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Sample {

	public static void main(String[] args) throws IOException {
	//File location
		File file=new File("C:\\Users\\dell\\eclipse-workspace\\MavenJune25Batch\\TestData\\TestExcel.xlsx");

		//To read the file
		FileInputStream finStream=new FileInputStream(file);
		
		//workbook
		Workbook w=new XSSFWorkbook(finStream);
		
		//To get sheet
		Sheet s = w.getSheet("data");
		
		
			Row r = s.getRow(1);
			
			for(int j=0;j<r.getPhysicalNumberOfCells();j++) {
				Cell c = r.getCell(j);
				System.out.println(c);
			
		}
		
	}

}
