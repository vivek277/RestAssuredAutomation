package api.utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name="ExcelData")
	public Object[][] getdata(){
		return ExcelReader.readExcelData();
	}
}
