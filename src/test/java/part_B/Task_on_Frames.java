package part_B;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Task_on_Frames {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dr.get("https://demo.automationtesting.in/Frames.html");
//		dr.switchTo().frame("SingleFrame");
//		WebElement frame1 = dr.findElement(By.xpath("//input[@type=\"text\"]"));
//		frame1.sendKeys("Sriram Reddy");
//		Thread.sleep(3000);
//		dr.switchTo().parentFrame();
		dr.findElement(By.xpath("//a[text()=\"Iframe with in an Iframe\"]")).click();
		WebElement sf1 = dr.findElement(By.xpath("//iframe[@src=\"MultipleFrames.html\"]"));
		dr.switchTo().frame(sf1);
		WebElement sf2 = dr.findElement(By.xpath("//iframe[@style=\"float: left;height: 250px;width: 400px\"]"));
		dr.switchTo().frame(sf2);
		WebElement frame2 = dr.findElement(By.xpath("//input[@type=\"text\"]"));
		frame2.sendKeys("Sriram Reddy");
		Thread.sleep(3000);
		dr.switchTo().defaultContent();
		dr.quit();

	}

}
