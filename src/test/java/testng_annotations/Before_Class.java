package testng_annotations;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Before_Class {

	@BeforeClass
	void login() {
		System.out.println("This is Login....");
	}
	
	
	@Test(priority = 1)
	void search() {
		System.out.println("This is search....");
	}
	
	
	@Test(priority = 2)
	void advsearch() {
		System.out.println("This is advsearch....");
	}
	
	
	
	@AfterClass
	void logout() {
		System.out.println("This is logout...");
	}
	
	
	
}
