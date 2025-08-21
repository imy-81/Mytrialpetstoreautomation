package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;


	


	import java.io.File;
	import java.io.IOException;



	import java.io.File;
	import java.io.IOException;

	public class DataProviders {
	    @DataProvider(name = "Data")
	    public String[][] getAllData() throws IOException {
	        String path = System.getProperty("user.dir") + "//testdata//Mytrialpetstore.xlsx";
	        System.out.println("Excel path: " + path + ", Exists: " + new File(path).exists());
	        XLUtility xl = new XLUtility(path);
	        int rawRowCount = xl.getRowCount("Sheet1");
	        int rowCount = rawRowCount + 1; // Total rows
	        int colCount = xl.getCellCount("Sheet1", 0);
	        System.out.println("Raw row count: " + rawRowCount + ", Total rows: " + rowCount + 
	                          ", Columns: " + colCount);

	        if (rowCount <= 1) return new String[0][0];
	        String[][] apidata = new String[rowCount - 1][colCount];

	        for (int i = 1; i <= rawRowCount; i++) {
	            for (int j = 0; j < colCount; j++) {
	                String data = xl.getCellData("Sheet1", i, j);
	                apidata[i - 1][j] = (data != null) ? data : "";
	                System.out.println("Row " + i + ", Col " + j + ": " + apidata[i - 1][j]);
	            }
	        }
	        return apidata;
	    }

	    @DataProvider(name = "UserNames")
	    public String[] getUserNames() throws IOException {
	        String path = System.getProperty("user.dir") + "//testdata//Mytrialpetstore.xlsx";
	        System.out.println("Excel path: " + path + ", Exists: " + new File(path).exists());
	        XLUtility xl = new XLUtility(path);
	        int rawRowCount = xl.getRowCount("Sheet1");
	        int rowNum = rawRowCount + 1; // Total rows
	        System.out.println("Raw row count: " + rawRowCount + ", Total rows: " + rowNum);

	        if (rowNum <= 1) return new String[0];
	        String[] apidata = new String[rowNum - 1];

	        for (int i = 1; i <= rawRowCount; i++) {
	            String data = xl.getCellData("Sheet1", i, 1); // Username in column 1
	            apidata[i - 1] = (data != null && !data.isEmpty()) ? data : "default";
	            System.out.println("Username Row " + i + ": " + apidata[i - 1]);
	        }
	        return apidata;
	    }
	}
	    
	  /*  @DataProvider(name = "UserName2")
	    public Object[][] updateusernames() throws IOException {
	        String path = System.getProperty("user.dir") + "//testdata//restassureddoc.xlsx";
	        XLUtility xl = new XLUtility(path);

	        int rownum = xl.getRowCount("Sheet1");
	        int colnum = xl.getCellCount("Sheet1", 1); // <-- Now defined

	        Object[][] apidata = new Object[rownum - 1][colnum]; // matches your 4 params

	        for (int i = 1; i < rownum; i++) { // skip header
	            for (int j = 0; j < colnum; j++) {
	                apidata[i - 1][j] = xl.getCellData("Sheet1", i, j);
	            }
	        }

	        return apidata;
	    }*/


	




