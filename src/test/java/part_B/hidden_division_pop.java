package part_B;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class hidden_division_pop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dr.get("https://www.makemytrip.com/flights/");
		dr.findElement(By.xpath("//span[@class=\"commonModal__close\"]")).click();
		Thread.sleep(2000);
		WebElement calender = dr.findElement(By.xpath("//label[@for=\"departure\"]"));
		calender.click();
        WebElement nextmnthicon = dr.findElement(By.xpath("//span[@aria-label=\"Next Month\"]"));
        for(int i=0;i<5;i++) {
        	nextmnthicon.click();
        	Thread.sleep(2000);
        }
		WebElement date = dr.findElement(By.xpath("//span[text()=\"Book round trip for great savings\"]/../../../../..//div[@aria-label=\"Wed Nov 11 2026\"]"));
		date.click();
		Thread.sleep(2000);
		dr.quit();

	}

}
