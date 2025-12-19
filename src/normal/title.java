package normal;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class title {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  WebDriver SR;
  SR=new ChromeDriver();
  SR.get("https://www.google.com");
  String HSR=SR.getTitle();
  System.out.println("actual title is:"+HSR);
  String exe="gOOgle";
  if (HSR.equals(exe))
  {
	  System.out.println("Pass");
  }
  else
  {
	  System.out.println("Fail");
  }
	}

}
