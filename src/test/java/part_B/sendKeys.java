package part_B;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class sendKeys {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dr.get("https://demowebshop.tricentis.com/");
		Actions act=new Actions(dr);
		WebElement we = dr.findElement(By.id("small-searchterms"));
		//act.sendKeys(we, "mobile").perform();
		//act.keyDown(we,Keys.SHIFT ).sendKeys("mobile").keyUp(we, Keys.SHIFT).perform();
		act.keyDown(Keys.SHIFT ).sendKeys(we,"mobile").keyUp(Keys.SHIFT).perform();
		Thread.sleep(2000);
		dr.quit();

	}

}
