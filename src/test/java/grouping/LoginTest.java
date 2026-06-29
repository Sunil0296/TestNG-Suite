package grouping;

import org.testng.annotations.Test;

public class LoginTest {

	
	@Test(priority = 1 , groups = {"sanity"})
	void loginByEmail() {
		System.out.println("This is email");
	}
	
	
	@Test(priority = 2, groups = { "sanity"})
	void loginByFacebook() {
		System.out.println("This is facebook");
	}
	
	
	
	@Test(priority = 3 , groups = {"sanity"})
	void loginByInstagram() {
System.out.println("This is instagram..");
}
	
}
