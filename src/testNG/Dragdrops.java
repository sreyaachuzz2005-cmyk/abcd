package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Dragdrops {
WebDriver dv;
@BeforeTest
public void DDtest()
{
	dv=new ChromeDriver();
}
@BeforeMethod
public void DDM()
{
	dv.get("https://demoqa.com/droppable");
}
@Test
public void DDT()
{
	JavascriptExecutor js=(JavascriptExecutor)dv;
	js.executeScript("window.scrollBy(0,250)","");
	
	WebElement S = dv.findElement(By.xpath("//*[@id=\"draggable\"]"));
	
			WebElement G = dv.findElement(By.xpath("//*[@id=\"droppable\"]"));
			
			dv.manage().window().maximize();
			Actions B=new Actions(dv);
			B.dragAndDrop(S, G);
			B.perform();
			
			String text=G.getText();
			String expected="Dropped";
			if(text.equalsIgnoreCase(expected))
			{
				System.out.println("Pass");
			}
			else
			{
				System.out.println("fail");
			}
			
}
}
