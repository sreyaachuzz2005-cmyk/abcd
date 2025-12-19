package junittt;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Link_Valoidation {
WebDriver Fr;
String urlbase="https://www.google.com/";
@Before
public void link()
{
	Fr=new ChromeDriver();
	Fr.get(urlbase);
}
@Test
public void testlink() throws IOException
{
	URL Obj=new URL(urlbase);
	HttpURLConnection con=(HttpURLConnection)Obj.openConnection();
	int responsecode=con.getResponseCode();
	
	System.out.println("responsecode="+responsecode);
	con.connect();
	
	if(con.getResponseCode()==200)
	{
	System.out.println("valid");
	}
	else
	{
		System.out.println("Invalid");
	}
	}
}

