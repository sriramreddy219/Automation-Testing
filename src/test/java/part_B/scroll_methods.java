package part_B;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class scroll_methods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dr.get("https://demowebshop.tricentis.com/");
		Actions act=new Actions(dr);
		//Scroll to element
//		WebElement we = dr.findElement(By.xpath("//a[text()='Google+']"));
//		act.scrollToElement(we).perform();
//		act.click(we).perform();
		
		//Scroll by Amount method
		act.scrollByAmount(0, 300).perform();
		Thread.sleep(2000);
		act.scrollByAmount(0, 300).perform();
		Thread.sleep(2000);
		act.scrollByAmount(0, -600).perform();
		Thread.sleep(2000);
		WebElement we = dr.findElement(By.linkText("Log in"));
		act.click(we).perform();

	}

}
