package junittt;

import java.io.File;
import java.io.IOException;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShort {
WebDriver DR;
@Before 
public void BEF()
{
	DR=new ChromeDriver();
	DR.get("https://www.amazon.in/");
}
@Test
public void test1() throws IOException
{
File Src=((TakesScreenshot)DR).getScreenshotAs(OutputType.FILE);
FileHandler.copy(Src, new File("C:\\Softwaretesting\\Screenshort.png"));
}
}




















