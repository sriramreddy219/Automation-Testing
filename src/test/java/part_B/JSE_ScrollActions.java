package part_B;

import java.awt.Window;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class JSE_ScrollActions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dr.get("https://demowebshop.tricentis.com/");
		JavascriptExecutor JSE=(JavascriptExecutor)dr;
//		JSE.executeScript("window.scrollBy(0,500)");
//		Thread.sleep(2000);
//		JSE.executeScript("window.scrollBy(0,300)");
//		JSE.executeScript("window.scrollTo(0,1000)");
//		Thread.sleep(2000);
//		JSE.executeScript("window.scrollTo(0,300)");
		Thread.sleep(2000);
		JSE.executeScript("window.scrollTo(0,document.body.scrollHeight)");

	}

}
