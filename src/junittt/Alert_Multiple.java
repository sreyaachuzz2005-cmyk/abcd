package junittt;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Alert;
public class Alert_Multiple {
WebDriver Dr;
@Before
public void Alert()
{
	Dr=new ChromeDriver();
	Dr.get("file:///C:/Users/Admin/Documents/Sreya%20Testing/web.html");
}
@Test 
public void alertT()
{
	Dr.findElement(By.xpath("/html/body/input[1]")).click();
	Alert S=Dr.switchTo().alert();
	String actual=S.getText();
	
	String exp="Hello iam T box";
	if(actual.equals(exp))
	{
		System.out.println("pass");
	}
	else
	{
		System.out.println("Fail");
	}
	//S.accept();
	S.dismiss();
	Dr.findElement(By.xpath("/html/body/input[2]")).sendKeys("Sreya");
	Dr.findElement(By.xpath("/html/body/input[3]")).sendKeys("Sre");
	
	
}

}
