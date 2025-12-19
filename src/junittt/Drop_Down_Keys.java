package junittt;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Drop_Down_Keys {
WebDriver SP;
@Before
public void DDK()
{
	SP=new ChromeDriver();
	SP.get("https://register.rediff.com/register/register.php?FormName=user_details");
}
@Test
public void  DDKT()
{
	WebElement Day = SP.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[1]"));
	Select Obj=new Select(Day);
	Obj.selectByValue("08");
	
	List<WebElement> Size = Obj.getOptions();
	System.out.println("Count Day:"+Size.size());
	
	 WebElement Month = SP.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[2]"));
	 Select obj2=new Select(Month);
	 obj2.selectByValue("APR");
	 
	 List<WebElement> Size2 = obj2.getOptions();
	 System.out.println("Count Mon;"+Size2.size());
	 
	 WebElement year = SP.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[8]/select[3]"));
	 Select Obj3=new Select(year);
	 Obj3.selectByIndex(8);
	 
	 List<WebElement> size3 = Obj3.getOptions();
	 System.out.println("Count year:"+size3.size());
}
}
