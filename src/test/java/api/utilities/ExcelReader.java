package api.utilities;



import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

	public class ExcelReader {
		
		public static Object[][] readExcelData(){
			
		try {
			FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/testData/data.xlsx");
			
			XSSFWorkbook wb = new XSSFWorkbook(fis);
			XSSFSheet sh = wb.getSheet("Sheet1");
			
			int Row = sh.getPhysicalNumberOfRows();
			int Col = sh.getRow(0).getLastCellNum();
			
			Object[][] data = new Object[Row - 1][Col];
			DataFormatter formatter = new DataFormatter();
			
			for(int i =1;i<Row;i++) 
			   {
				for(int j=0;j<Col;j++)
				{
					data[i-1][j]= formatter.formatCellValue(sh.getRow(i).getCell(j));
				}
			   }
			wb.close();
			fis.close();
			return data;
		    } catch(Exception e) {
			e.printStackTrace();
			throw new RuntimeException("Excel data loading failed");
		    }	
		}
}
