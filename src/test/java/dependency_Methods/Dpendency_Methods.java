package dependency_Methods;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Dpendency_Methods {

	@Test(priority = 1)
	void openApp() {
		System.out.println("This is opne app");
		Assert.assertTrue(true);
	}
	
	
	@Test(priority = 2 , dependsOnMethods = {"openApp"})
	void login() {
		System.out.println("This is login...");
		Assert.assertTrue(true);
	}
	
	
	@Test(priority = 3 , dependsOnMethods = {"login"})
	void search() {
		System.out.println("This is search");
		Assert.assertTrue(false);
	}
	
	@Test(priority = 4 , dependsOnMethods = {"login" , "search"})
	void advsearch() {
		System.out.println("This is advsearch..");
		Assert.assertTrue(true);
	}
	
	@Test(priority = 5)
	void logout() {
		System.out.println("This is logout..");
	}
}
