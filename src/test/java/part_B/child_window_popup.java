package part_B;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class child_window_popup {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		dr.get("https://www.shoppersstack.com/products_page/51");
		Thread.sleep(3000);
		String parentId=dr.getWindowHandle();
		WebElement icon = dr.findElement(By.id("compare"));
		icon.click();
		Thread.sleep(3000);
		Set<String> sids = dr.getWindowHandles();
		System.out.println(sids);
		for(String id: sids) {
			if(id.equals(parentId)) {
				dr.switchTo().window(id);
				break;
			}
		}
		dr.switchTo().window(parentId);
		dr.close();
		for(String id:sids) {
			if(!id.equals(parentId)) {
				dr.switchTo().window(id);
				break;
			}
		}
		dr.manage().window().maximize();
		Thread.sleep(3000);
		System.out.println(dr.getTitle());
		dr.quit();
	}

}
