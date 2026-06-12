package part_B;

import java.nio.channels.spi.SelectorProvider;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class select_class {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		dr.get("https://www.selenium.dev/selenium/web/formPage.html");
		WebElement v = dr.findElement(By.id("multi"));
		Select s=new Select(v);
		System.out.println(s.isMultiple());
		s.deselectByValue("eggs");
		Thread.sleep(2000);
		s.deselectByValue("sausages");
		Thread.sleep(2000);
		s.selectByValue("ham");
		s.selectByValue("onion gravy");
		System.out.println(s.getFirstSelectedOption().getText());
		List<WebElement> e = s.getAllSelectedOptions();
		System.out.print("All select options: ");
		for(WebElement web:e) {
			System.out.print(web.getText()+" , ");
		}
		System.out.println();
		List<WebElement> e2 = s.getOptions();
		System.out.print("options : ");
		for(WebElement web2:e2) {
			System.out.print(web2.getText()+" , ");
		}
		s.deselectAll();
		dr.quit();

	}

}
