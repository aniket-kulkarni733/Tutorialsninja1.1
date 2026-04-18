package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	//DataProvider 1
	
	@DataProvider(name = "LoginData")
	public String[][] getData() throws IOException
	{
		String path = ".\\testData\\Opencart_LoginData.xlsx";  // taking excel file from testData
		
		ExcelUtility xlutil = new ExcelUtility(path); // Creating an object for ExcelUtility class
		
		int totalrows = xlutil.getRowCount("Sheet1");
		int totalcols = xlutil.getCellCount("Sheet1", 1);
		
		String logindata[][] = new String [totalrows][totalcols]; // Created two dimensional array which can store the user and password data
		
		for(int i=1;i<=totalrows;i++) //1 - not capturing header data // read the data from excel and storing in two dimensional array
		{
			for(int j=0;j<totalcols;j++)
			{
				logindata[i-1][j]= xlutil.getCellData("Sheet1", i, j); // 1, 0
			}
		}
		return logindata; // returning two dimensional array
	}
	
	//DataProvider 2
	
	//DataProvider 3
	
	//DataProvider 4

}
