package testNG;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Crossbrowser {
WebDriver Dv;
@Parameters("browser")
@BeforeTest
public void setup(String browser)
{
	if(browser.equalsIgnoreCase("firefox"))
	{
		Dv=new FirefoxDriver();
	}
	else if (browser.equalsIgnoreCase("Chrome"))
	{
		Dv=new ChromeDriver();
	}
	else if (browser.equalsIgnoreCase("edge"))
	{
		Dv=new EdgeDriver();
	}
}
@Test
public void Fb()
{
	Dv.get("hhtps://www.facebook.com/");
}
}
