package part_B;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class clickAndHold {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dr.get("https://demowebshop.tricentis.com/");
		Actions act=new Actions(dr);
		WebElement we = dr.findElement(By.className("ico-register"));
		act.clickAndHold(we).perform();
	
		Thread.sleep(3000);
		act.release(we).perform();
		Thread.sleep(2000);
		dr.quit();
		
		
		

	}

}
