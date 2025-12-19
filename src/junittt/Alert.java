package junittt;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {
WebDriver AD;
@Before
public void alert()
{
	AD=new ChromeDriver();
	AD.get("file:///C:/Users/Admin/Documents/Sreya%20Testing/web.html");
	
}
@Test
public void alerttest()
{
	AD.findElement(By.xpath("/html/body/input[1]")).click();
	AD.switchTo().alert().accept();
	AD.findElement(By.xpath("/html/body/input[2]")).sendKeys("Sreya");
	AD.findElement(By.xpath("/html/body/input[3]")).sendKeys("V");
}
}
