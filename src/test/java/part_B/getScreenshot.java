package part_B;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class getScreenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dr.get("https://demowebshop.tricentis.com/");
		WebElement logo = dr.findElement(By.xpath("//img[@alt=\"Tricentis Demo Web Shop\"]"));
		File temp = logo.getScreenshotAs(OutputType.FILE);
		File file = new File("./Screenshots/logo.png");
		FileHandler.copy(temp, file);
		

	}

}
