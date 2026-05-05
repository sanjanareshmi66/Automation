package datadriventesting;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ToFetchDataFromExcelSheet {
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
	
        FileInputStream fis = new FileInputStream("./TestData/Testscript.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        wb.getSheet("test").getRow(1).getCell(1).getStringCellValue();
        
        
	}
        
        

}
