package testNG;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Window_Handling {
WebDriver dv;
@BeforeTest
public void GWHtest()
{
	dv=new ChromeDriver();
	
}
@BeforeMethod
public void GWHmeth()
{
	dv.get("http://www.demo.guru99.com/popup.php");
}
@Test
public void Win()
{
	String parantwindow=dv.getWindowHandle();
	System.out.println("parent window title="+dv.getTitle());
	dv.findElement(By.xpath("/html/body/p[1]/a")).click();
	
	
	Set<String> allwindowhandles = dv.getWindowHandles();
	
	for(String handle:allwindowhandles)
	{
		System.out.println(handle);
		
		if(!handle.equalsIgnoreCase(parantwindow))
		{
			dv.switchTo().window(handle);
			dv.findElement(By.xpath("/html/body/form/table/tbody/tr[5]/td[2]/input")).sendKeys("askj@gmail.com");
			dv.findElement(By.xpath("/html/body/form/table/tbody/tr[6]/td[2]/input")).click();
			
			dv.switchTo().window(parantwindow);
			
		}
		dv.switchTo().newWindow(WindowType.WINDOW);
		dv.get("http://www.demo.guru99.com/popup.php");
	}
}
}
