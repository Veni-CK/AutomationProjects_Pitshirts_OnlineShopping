package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name = "PriceRangeData")
    public static Object[][] getPriceRangeData() throws IOException {
        String path = System.getProperty("user.dir") + "/testData/PriceRange.xlsx";
        ExcelUtility xl = new ExcelUtility(path);
        String sheet = "Sheet1";

        int rows = xl.getRowCount(sheet); // last row num (0-based) - if 1 row of header + 1 data => returns 1
        // We'll assume row 0 is header, data starts at row 1
        int dataRows = rows; // excel utility returns lastRowNum; if rows==1, there's 1 data row in row index 1.

        // For simplicity, read from row 1 only (if only one row present). But to support multiple rows:
        int totalDataRows = rows; // lastRowNum
        Object[][] data = new Object[totalDataRows][2];
        // read each data row starting from 1..lastRowNum inclusive
        for (int i = 1; i <= rows; i++) {
            // getStringData returns string; we store as strings (test will convert or send as string)
            String from = xl.getStringData(sheet, i, 0);
            String to = xl.getStringData(sheet, i, 1);
            data[i - 1][0] = from;
            data[i - 1][1] = to;
        }
        return data;
    }
}
