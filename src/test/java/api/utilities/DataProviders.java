package api.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class DataProviders {
	@DataProvider(name = "AllData")
	public static Object[][] getAllData() {

		String path = "C:\\Users\\RohitSathe\\Desktop\\RestAssuredDemoFramework\\src\\test\\resources\\files\\Test_Data.xlsx";
		String sheetName = "Sheet2"; // give correct sheet

		Object[][] allData = null;

		try {
			ExcelUtilities xlUtil = new ExcelUtilities(path);

			int rowCount = xlUtil.getRowCount(sheetName);
			int colCount = xlUtil.getColumnCount(sheetName, 1);

			allData = new Object[rowCount - 1][colCount]; // skip header

			for (int i = 1; i < rowCount; i++) {

				for (int j = 0; j < colCount; j++) {

					String value = xlUtil.readCellData(sheetName, i, j);
					allData[i - 1][j] = value;
				}
			}

		} catch (Exception e) {
			System.out.println("Error reading Excel: " + e);
		}

		return allData;
	}

	@DataProvider(name = "UserNames")
	public static Object[][] getUsersNames() {

		String path = "C:\\Users\\RohitSathe\\Desktop\\RestAssuredDemoFramework\\src\\test\\resources\\files\\Test_Data.xlsx";
		String sheetName = "Sheet3";

		Object[][] userData = null;

		try {
			ExcelUtilities xlUtil = new ExcelUtilities(path);

			int rowCount = xlUtil.getRowCount(sheetName);
			userData = new Object[rowCount - 1][1];

			for (int i = 1; i < rowCount; i++) {
				userData[i - 1][0] = xlUtil.readCellData(sheetName, i, 0);

				System.out.println("Username: " + userData[i - 1][0]); // DEBUG
			}

		} catch (Exception e) {
			System.out.println(e);
		}

		return userData;
	}
}
