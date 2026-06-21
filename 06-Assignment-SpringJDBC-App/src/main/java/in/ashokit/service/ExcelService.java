package in.ashokit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.modal.User;
import in.ashokit.readExcel.ReadExcelFile;

@Service
public class ExcelService 
{
	@Autowired
	private ReadExcelFile readExcelFile;
	@Autowired
	private DatabaseInserterService databaseInserterService;
	
	public void readingService(String path)
	{
		readExcelFile.readExcel(path);
	}
	public void insertionService(String path)
	{
		//getting list of objects
		List<User> list = readExcelFile.convertExcelDataToObject(path);
		//inserting all objects to database
		databaseInserterService.insertAllData(list);
	}
	
}
