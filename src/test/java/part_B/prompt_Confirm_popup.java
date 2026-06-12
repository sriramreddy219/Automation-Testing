package part_B;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class prompt_Confirm_popup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dr.get("https://www.selenium.dev/selenium/web/alerts.html#");
		//confirmation popup
//		WebElement confirm = dr.findElement(By.id("confirm"));
//		confirm.click();
//		Thread.sleep(2000);
//		Alert alt = dr.switchTo().alert();
//		Thread.sleep(2000);
//		alt.accept();
		
		//prompt popup
		
		WebElement prompt = dr.findElement(By.id("prompt"));
		prompt.click();
		Thread.sleep(2000);
		Alert alt = dr.switchTo().alert();
		System.out.println(alt.getText());
		Thread.sleep(2000);
		alt.sendKeys("sriram");
		alt.dismiss();
		Thread.sleep(2000);
		dr.quit();
		

	}

}
