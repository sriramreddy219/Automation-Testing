package part_B;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class alerts {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dr.get("https://demowebshop.tricentis.com/");
		Thread.sleep(3000);
		WebElement searchbtn = dr.findElement(By.xpath("//input[@type=\"submit\"]"));
		searchbtn.click();
		Thread.sleep(2000);
		Alert alt = dr.switchTo().alert();
		alt.accept();

	}

}
