package day1_10092025;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationsDemo {
	
	@BeforeSuite
	public void bSuite() {
		System.out.println("Before Suite Method");
	}
	
	@BeforeTest
	public void bTest() {
		System.out.println("Before Test Method");
	}
	
	@BeforeClass
	public void bClass() {
		System.out.println("Before Class Method");
	}
	
	@BeforeMethod
	public void bMethod() {
		System.out.println("Before Method Method");
	}
	@Test
	public void test1() {
		System.out.println("Test Method 1");
	}
	
	@Test
	public void test2() {
		System.out.println("Test Method 2");
	}
	
	@AfterMethod
	public void aMethod() {
		System.out.println("After Method Method");
	}
	
	@AfterClass
	public void aClass() {
		System.out.println("After Class Method");
	}
	
	@AfterTest
	public void aTest() {
		System.out.println("After Test Method");
	}
	
	@AfterSuite
	public void aSuite() {
		System.out.println("After Suite Method");
	}

}
