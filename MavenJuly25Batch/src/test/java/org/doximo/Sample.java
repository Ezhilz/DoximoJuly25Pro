package org.doximo;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Sample {

	public static void main(String[] args) throws IOException {
		//File location
		File file=new File("C:\\Users\\dell\\eclipse-workspace\\MavenJuly25Batch\\SampleData\\datanew1.xlsx");
				
		//Workbook
		Workbook w = new XSSFWorkbook();
		
		Sheet s = w.createSheet("input");
		
		Row r = s.createRow(0);
		
		Cell c = r.createCell(0);
		
		c.setCellValue("selenium");
		
		FileOutputStream fout=new FileOutputStream(file);
		w.write(fout);
		
		System.out.println("Done....");
		
	}

}
