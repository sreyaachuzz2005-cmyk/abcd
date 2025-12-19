package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Actionsss {
WebDriver dv;

@BeforeTest
public void sets()
{
	dv=new EdgeDriver();
}
@BeforeMethod
public void urload()
{
	dv.get("https://www.facebook.com/");
}
@Test
public void actionss() throws InterruptedException
{
	WebElement fullname = dv.findElement(By.xpath("//*[@id=\"email\"]"));
			fullname.sendKeys("5865541225");
	WebElement SEC = dv.findElement(By.xpath("//*[@id=\"pass\"]"));
			
			Actions act=new Actions(dv);
	
	act.keyDown(fullname, Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL);
	act.keyDown(fullname, Keys.CONTROL).sendKeys("c").keyUp(Keys.CONTROL);
	act.keyDown(SEC,Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL);
	act.build().perform();
}
}

