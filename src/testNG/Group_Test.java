package testNG;

import org.testng.annotations.Test;

public class Group_Test {
@Test(groups= {"Sanity"})
public void main1()
{
	System.out.println("This is Sanity testing");
}
@Test(groups= {"Smoke","Sanity"})
public void main2()
{
	System.out.println("This is Smoke and Sanity testing");

}
@Test(groups= {"Regression"})
public void main3()
{
	System.out.println("This is Regression testing");
}
@Test(groups= {"Smoke"})
public void main4()
{
	System.out.println("This is Smoke Testing");
}
}
