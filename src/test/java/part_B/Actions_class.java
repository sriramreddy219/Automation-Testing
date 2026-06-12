package part_B;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Actions_class {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dr.get("https://www.selenium.dev/selenium/web/mouse_interaction.html");
		Actions act=new Actions(dr);
		//act.contextClick().perform();
		
		Thread.sleep(2000);
		WebElement we = dr.findElement(By.id("clickable"));
		act.click(we).perform();
		Thread.sleep(2000);
		act.doubleClick(we).perform();
		Thread.sleep(2000);
		act.contextClick(we).perform();
		Thread.sleep(2000);
		
		//click And hold
		WebElement we2 = dr.findElement(By.id("click"));
		act.clickAndHold(we2).release().perform();
		dr.quit();
		

	}

}
