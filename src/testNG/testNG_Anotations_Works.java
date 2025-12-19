package testNG;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class testNG_Anotations_Works {
WebDriver Ab;
@BeforeMethod
public void BefTest()
{
	System.out.println("Browserlaunch");
}
@BeforeMethod
public void BefMeth()
{
	System.out.println("url");
}
@Test (priority=1,dependsOnMethods="test2")
public void test1()
{
	System.out.println("test1");
}
@Test(invocationCount=2)
public void test2()
{
	System.out.println("test2");
}
@Test
public void test3()
{
	System.out.println("test3");
}
@AfterMethod
public void aftermeth()
{
	System.out.println("Screenshort");
}
@AfterTest
public void tests()
{
	System.out.println("quit");
}
}


