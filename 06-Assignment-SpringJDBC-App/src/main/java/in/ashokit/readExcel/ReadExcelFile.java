package in.ashokit.readExcel;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Repository;

import in.ashokit.modal.User;
@Repository
public class ReadExcelFile 
{
	public void readExcel(String path)
	{
		try {
			
            FileInputStream file = new FileInputStream(path);

            Workbook workbook = new XSSFWorkbook(file);
            Sheet sheet = workbook.getSheetAt(0); // first sheet

            for (Row row : sheet) {
                for (Cell cell : row) {

                    switch (cell.getCellType()) {
                        case STRING:
                            System.out.print(cell.getStringCellValue() + "\t");
                            break;

                        case NUMERIC:
                            System.out.print(cell.getNumericCellValue() + "\t");
                            break;

                        case BOOLEAN:
                            System.out.print(cell.getBooleanCellValue() + "\t");
                            break;

                        default:
                            System.out.print(" \t");
                    }
                }
                System.out.println(); // next row
            }

            workbook.close();
            file.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	public List<User> convertExcelDataToObject(String filePath) 
	{
        List<User> list = new ArrayList<>();
        
        try 
        {
            FileInputStream file = new FileInputStream(filePath);
            Workbook workbook = new XSSFWorkbook(file);
            Sheet sheet = workbook.getSheetAt(0);

            boolean isFirstRow = true;

            for (Row row : sheet) {

                if (isFirstRow) { // skip header
                    isFirstRow = false;
                    continue;
                }

                int id = (int) row.getCell(0).getNumericCellValue();
                String name = row.getCell(1).getStringCellValue();
                String location = row.getCell(2).getStringCellValue();

                User user = new User(id, name, location);
                list.add(user);
            }

            workbook.close();
            file.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
