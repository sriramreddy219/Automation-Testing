package part_B;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class fluent_wait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		dr.get("https://www.shoppersstack.com/");
		dr.findElement(By.className("featuredProducts_cardBody__l4gLE")).click();
		dr.findElement(By.id("Check Delivery")).sendKeys("509410");
		FluentWait wait=new FluentWait(dr);
		wait.pollingEvery(Duration.ofSeconds(2));
		wait.withTimeout(Duration.ofSeconds(15));
		wait.until(ExpectedConditions.elementToBeClickable(By.id("Check")));
		dr.findElement(By.id("Check")).click();


	}

}
