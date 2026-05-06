package com.testing.assignment9.utilities;

import org.testng.annotations.DataProvider;
import java.util.List;

public class DataProviderClass {

    @DataProvider(name = "amazonProducts")
    public Object[][] getProductData() {
        ExcelReader reader = new ExcelReader();
        String path = "src/test/resources/testdata/AmazonProducts.xlsx";

        List<String> productList = reader.getExcelData(path);

        Object[][] data = new Object[productList.size()][1];
        for (int i = 0; i < productList.size(); i++) {
            data[i][0] = productList.get(i);
        }
        return data;
    }
}