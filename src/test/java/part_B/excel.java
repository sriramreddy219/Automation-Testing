package part_B;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class excel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException, InterruptedException {
		WebDriver dr=null;
		// TODO Auto-generated method stub
		FileInputStream fis = new FileInputStream("./src/test/resources/TestScriptData.xlsx");
		
		//control workbook
		Workbook wb = WorkbookFactory.create(fis);
		//control sheet
		Sheet sh = wb.getSheet("Registration");
		//control row
		Row row = sh.getRow(0);
		//control cell
		Cell cell = row.getCell(1);
		//fetch data from cell
		String firstname = cell.getStringCellValue();
		Cell cell1 = row.getCell(3);
		String lastname = cell1.getStringCellValue();
		Cell cell2 = row.getCell(5);
		String email = cell2.getStringCellValue();
		Cell cell3 = row.getCell(7);
		String password = cell3.getStringCellValue();
		
		
		// to fetch common data
		FileInputStream fis1 = new FileInputStream("./src/main/resources/demoWebShop Common Data.properties");
		Properties pobj = new Properties();
		pobj.load(fis1);
		
		String URL = pobj.getProperty("url");
		String browser = pobj.getProperty("browser");
		
		
		
		if(browser.equals("chrome"))
			dr=new ChromeDriver();
		else if(browser.equals("firefox"))
			dr=new FirefoxDriver();
		
		
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dr.get(URL);
		Thread.sleep(3000);
		
		
		//register link
		WebElement register = dr.findElement(By.xpath("//a[text()=\"Register\"]"));
		Thread.sleep(2000);
		register.click();
		Thread.sleep(2000);
		
		// firstname element
		WebElement fn = dr.findElement(By.id("FirstName"));
		fn.sendKeys(firstname);
		Thread.sleep(2000);
		
		//lastname element
		WebElement ln = dr.findElement(By.id("LastName"));
		ln.sendKeys(lastname);
		Thread.sleep(2000);
		
		//email element
		WebElement em = dr.findElement(By.id("Email"));
		em.sendKeys(email);
		Thread.sleep(2000);
		
		//password element
		WebElement psd = dr.findElement(By.id("Password"));
		psd.sendKeys(password);
		Thread.sleep(2000);
		
		//confirm password element
		WebElement cpsd = dr.findElement(By.id("ConfirmPassword"));
		cpsd.sendKeys(password);
		Thread.sleep(2000);
		
		// register button
		WebElement regBtn = dr.findElement(By.id("register-button"));
		regBtn.click();
		Thread.sleep(3000);
		dr.quit();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		System.out.println(firstname);
		System.out.println(lastname);
		System.out.println(email);
		System.out.println(password);
		
		
	}

} 
