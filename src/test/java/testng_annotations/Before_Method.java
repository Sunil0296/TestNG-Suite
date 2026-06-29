package testng_annotations;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Before_Method {

	
	
	@BeforeMethod
	void login() {
		System.err.println("this is login....");
	}
	
	
	@Test(priority = 1)
	void search() {
		System.out.println("this is search..");
	}
	
	
	@Test(priority = 2)
	void advsearch() {
		System.out.println("this is advsearch...");
	}
	
	
	@AfterMethod
	void logout() {
System.out.println("this is logout....");
}
}
