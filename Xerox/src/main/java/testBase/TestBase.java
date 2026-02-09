package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.Scenario;

public class TestBase {

	static protected WebDriver driver;
	static protected Properties prop;
	static Scenario message;  

	public void init() {
		driver = new ChromeDriver();
	}

	public void LoadProperty() throws IOException {
		prop= new Properties();
		FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+"/src/main/java/config/Config.properties");
		prop.load(fis);
	}

	
	public void ReadExcel() throws IOException {
		
		File excFile= new File(System.getProperty("user.dir")+"/src/test/resources/Data/DataSheet.xlsx");
		FileInputStream fis = new FileInputStream(excFile);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet= workbook.getSheetAt(0);
		
		Row r;
		
		int lastrow=sheet.getLastRowNum();
		for(int i=0;i<=lastrow;i++) {
			r=sheet.getRow(i);
			int columnnumber=r.getLastCellNum();
			for(int j=0;j<columnnumber;j++) {
				Cell cell=r.getCell(j);
				System.out.println(cell.toString());
			}
		}
	}
	
	
			 


	
	public void launchApp() {
		driver.get(prop.getProperty("url"));
		driver.manage().window().maximize();
	}

	public void flush() {
		driver.quit();
	}

	public static byte[] takeScreenShotAfterEveryStep() {
		return ((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);

	}
}
