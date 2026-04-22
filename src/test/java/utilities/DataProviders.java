package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	//DataProvider1
	@DataProvider(name="LoginData")
	public String[][]  getData() throws IOException
	{
		String path= ".\\testData\\OpenCart_LoginData.xlsx"; //taking xl file from test data 
		ExcelUtility xlutil=new ExcelUtility(path);     //Creating a object for xlutils
		
		 int totalrows = xlutil.getRowCount("Sheet1");
		 int totalcol = xlutil.getCellCount("Sheet1", 1);
		
		String logindata[][]=new String [totalrows][totalcol]; //Created 2 dimancional array to store 
		
		for(int i=1;i<=totalrows;i++)
		{
			for(int j=0;j<totalcol;j++)
			{
				logindata[i-1][j]= xlutil.getCellData("Sheet1", i, j);
			}
		}
		
	return logindata;//returning 2 dimensional array
	}
	
}
	
	
	
	
	
	
	
	
	
	//DataProvider2
	
	
	//DataProvider3
	
	


