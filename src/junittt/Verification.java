package junittt;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Verification {
WebDriver HR;
@Before
public void SeleDis()
{ 
	HR=new ChromeDriver();
	HR.get("https://register.rediff.com/register/register.php?FormName=user_details");
	
}
@Test
public void DisSele()
{
	WebElement S = HR.findElement(By.xpath("/html/body/div[1]/div/div[1]/a/img"));
	if(S.isDisplayed())
	{
		System.out.println("Pass");
	}
	else
	{
		System.out.println("fail");
	}
	WebElement D = HR.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[9]/div/label[1]"));
	if(D.isSelected())
	{
		System.out.println("Pass");
	}
	else
	{
		System.out.println("Fail");
	}
}
}
