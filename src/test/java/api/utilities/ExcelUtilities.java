package api.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Date;

import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.xssf.usermodel.*;
import org.testng.annotations.DataProvider;

public class ExcelUtilities {

	public String path;

	// Constructor
	public ExcelUtilities(String path) {
		this.path = path;
	}

	// ===================== GET ROW COUNT =====================
	public int getRowCount(String sheetName) {

		int count = 0;

		try (FileInputStream input = new FileInputStream(path); XSSFWorkbook workbook = new XSSFWorkbook(input)) {

			XSSFSheet sheet = workbook.getSheet(sheetName);
			count = sheet.getPhysicalNumberOfRows();

		} catch (Exception e) {
			System.out.println("Error: " + e);
		}

		return count;
	}

	// ===================== GET COLUMN COUNT =====================
	public int getColumnCount(String sheetName, int rowNum) {

		int count = 0;

		try (FileInputStream input = new FileInputStream(path); XSSFWorkbook workbook = new XSSFWorkbook(input)) {

			XSSFSheet sheet = workbook.getSheet(sheetName);
			XSSFRow row = sheet.getRow(rowNum);

			if (row != null) {
				count = row.getPhysicalNumberOfCells();
			}

		} catch (Exception e) {
			System.out.println("Error: " + e);
		}

		return count;
	}

	// ===================== READ CELL DATA =====================
	public String readCellData(String sheetName, int rowNum, int colNum) {

		String cellValue = "";

		try (FileInputStream input = new FileInputStream(path); XSSFWorkbook workbook = new XSSFWorkbook(input)) {

			XSSFSheet sheet = workbook.getSheet(sheetName);
			XSSFRow row = sheet.getRow(rowNum);

			if (row == null)
				return "";

			XSSFCell cell = row.getCell(colNum);

			if (cell == null)
				return "";

			switch (cell.getCellType()) {

			case STRING:
				cellValue = cell.getStringCellValue();
				break;

			case NUMERIC:
				if (DateUtil.isCellDateFormatted(cell)) {
					Date date = cell.getDateCellValue();
					cellValue = date.toString();
				} else {
					cellValue = String.valueOf(cell.getNumericCellValue());
				}
				break;

			case BOOLEAN:
				cellValue = String.valueOf(cell.getBooleanCellValue());
				break;

			case FORMULA:
				cellValue = cell.getCellFormula();
				break;

			case BLANK:
				cellValue = "";
				break;

			default:
				cellValue = "";
			}

		} catch (Exception e) {
			System.out.println("Error reading cell: " + e);
		}

		return cellValue;
	}

}