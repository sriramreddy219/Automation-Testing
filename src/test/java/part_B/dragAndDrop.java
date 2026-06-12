package part_B;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class dragAndDrop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver dr=new ChromeDriver();
		dr.manage().window().maximize();
		dr.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		dr.get("https://www.selenium.dev/selenium/web/mouse_interaction.html");
		Actions act=new Actions(dr);
		WebElement we1 = dr.findElement(By.id("draggable"));
		WebElement we2 = dr.findElement(By.id("droppable"));
		act.dragAndDrop(we1, we2).perform();

	}

}
