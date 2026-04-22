package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	


		

	public FileInputStream fi;
	public FileOutputStream fo;
	public XSSFWorkbook workbook;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	String path;

	public ExcelUtility(String path)
	{
	this.path=path;
	}
	
	public int getRowCount(String sheetName) throws IOException
	{
	
	fi= new FileInputStream(path);
	workbook=new XSSFWorkbook(fi);
	sheet=workbook.getSheet(sheetName);
	int rowcount= sheet.getLastRowNum();
	fi.close(); 
	workbook.close();
	return rowcount;
	}

		

	public  int getCellCount(String sheetName, int rownum) throws IOException
	{
		fi= new FileInputStream(path );
		workbook=new XSSFWorkbook(fi);
		sheet=workbook.getSheet(sheetName);
		row= sheet.getRow(rownum);
		int cellcount= row.getLastCellNum();
		fi.close();
		workbook.close();
		return cellcount;
	}
	
	public  String getCellData(String sheetName,int rownum,int colnum) throws IOException
	{
		fi= new FileInputStream(path);
		workbook=new XSSFWorkbook(fi);
		sheet=workbook.getSheet(sheetName);
		row= sheet.getRow(rownum);
		cell=row.getCell(colnum);
	
		String data;
		try
		{
		//data=cell.toString();
		DataFormatter formatter=new DataFormatter();
		data= formatter.formatCellValue(cell);
		}
		catch(Exception e)
		{
			data="";
		}
		fi.close();
		workbook.close();
		return data;
	}
	
			
	public void setCellData(String sheetName,int rownum,int colnum, String data) throws IOException
	{
		File xlfile=new File(path);
		if(!xlfile.exists())
		{
		workbook=new XSSFWorkbook();
		fo=new FileOutputStream(path);
		workbook.write(fo);
		}
					
		fi= new FileInputStream(sheetName);
		workbook=new XSSFWorkbook(fi);
					
		if(workbook.getSheetIndex(sheetName)==-1)  //if sheet not exists then create new sheet
		workbook.createSheet(sheetName);
		sheet=workbook.getSheet(sheetName);
					
		if(sheet.getRow(rownum)==null) //if row not exits then create a row 
		sheet.createRow(rownum);
		row= sheet.getRow(rownum);
					
		cell=row.createCell(colnum);
		cell.setCellValue(data);
		fo=new FileOutputStream(path);
		workbook.write(fo);
		workbook.close();
		fi.close();
		fo.close();
				
				
				
			}
			
	 }

