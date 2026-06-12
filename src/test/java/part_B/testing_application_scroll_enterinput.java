package part_B;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class testing_application_scroll_enterinput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dr.get("https://demo.automationtesting.in/Frames.html");
		//JavascriptExecutor JSE=(JavascriptExecutor)dr;
		dr.findElement(By.xpath("(//input[@type=\"text\"])[1]")).sendKeys("akash");
		
		

	}

}
