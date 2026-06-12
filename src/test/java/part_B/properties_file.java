package part_B;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class properties_file {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=null;
		FileInputStream fis=new FileInputStream("./src/main/resources/common data.properties");
		Properties pobj=new Properties();
		pobj.load(fis);
		
		
		
		String URL = pobj.getProperty("url");
		String USERNAME = pobj.getProperty("username");
		String PASSWORD = pobj.getProperty("password");
		String Browser = pobj.getProperty("browser");
		if(Browser.equals("chrome"))
			dr=new ChromeDriver();
		
		else if(Browser.equals("firefox"))
			dr=new FirefoxDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		dr.get(URL);
		Thread.sleep(2000);
		
		
		WebElement username = dr.findElement(By.xpath("//input[@type=\"text\"]"));
		Thread.sleep(2000);
		username.sendKeys(USERNAME);
		Thread.sleep(2000);
		
		
		WebElement password = dr.findElement(By.id("_r_7_"));
		Thread.sleep(2000);
		password.sendKeys(PASSWORD);
		
		
		WebElement login = dr.findElement(By.xpath("//div[@aria-label=\"Log In\"]"));
		login.click();
		Thread.sleep(2000);
		dr.quit();

	}

}
