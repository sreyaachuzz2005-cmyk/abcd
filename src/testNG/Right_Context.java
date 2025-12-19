package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Right_Context {


WebDriver Dv;
@BeforeTest
public void setss()
{
	Dv=new ChromeDriver();
}
@BeforeMethod
public void urload()
{
	Dv.get("https://demo.guru99.com/test/simple_context_menu.html");
}
@Test
public void right()
{
	WebElement SV = Dv.findElement(By.xpath("//*[@id=\"authentication\"]/span"));
	Actions Act=new Actions(Dv);
	Act.contextClick(SV);
	Act.perform();
	
	
	WebElement VS = Dv.findElement(By.xpath("//*[@id=\"authentication\"]/ul/li[1]"));
	VS.click();
	Dv.switchTo().alert().accept();
	WebElement DS = Dv.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
	Act.doubleClick(DS);
	Act.perform();
	Dv.switchTo().alert().accept();
}
}

