package part_B;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class file_upload_popup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dr.get("https://www.naukri.com/");
		WebElement registerbtn = dr.findElement(By.id("register_Layer"));
		registerbtn.click();
		Thread.sleep(2000);
		
		WebElement exp = dr.findElement(By.xpath("//div[@data-val=\"exp\"]"));
		exp.click();
		
		
//		WebElement upload = dr.findElement(By.xpath("//button[text()=\"Upload Resume\"]"));
//		upload.click();
		WebElement fileupload = dr.findElement(By.id("resumeUpload"));
		fileupload.sendKeys("C:\\Users\\Srinivas\\Downloads\\Updated Resume.pdf");
		Thread.sleep(4000);
		dr.quit();
		

	}

}
