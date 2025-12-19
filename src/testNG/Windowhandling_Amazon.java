package testNG;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Windowhandling_Amazon {
WebDriver sv;
@BeforeTest
public void Ama()
{
	sv=new ChromeDriver();
}
@BeforeMethod
public void WinMeth()
{
	sv.get("https://www.amazon.in/");
}
@Test
public void Wintest()
{
	String parantwindow=sv.getWindowHandle();
 sv.findElement(By.xpath("//*[@id=\"twotabsearchtextbox\"]")).sendKeys("Mobiles");
 sv.findElement(By.xpath("//*[@id=\"nav-search-submit-button\"]")).click();
 
 
 
 Set<String> allwindowhandles = sv.getWindowHandles();
for(String handle:allwindowhandles)
{
	System.out.println(handle);
	if(handle.equalsIgnoreCase(parantwindow))
		
	{
		sv.manage().window().maximize();
		sv.switchTo().window(handle);
		sv.findElement(By.xpath("//*[@id=\"3c43df32-29ca-4184-aa53-399caf9e4ede\"]/div/div/div/div/span/div/div/div/div[1]/div/div[2]/div/span/a/div/img")).click();
		sv.findElement(By.xpath("/html/body/div[1]/div[1]/div/div[5]/div[1]/div[4]/div/div[1]/div/div[1]/div/div/div[2]/div/div[2]/div/form/div/div/div[39]/div[1]/span/span/span/input")).click();
		
		sv.switchTo().window(parantwindow);
		
	}
}
	
	
}
}
