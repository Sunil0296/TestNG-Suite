package grouping;

import org.testng.annotations.Test;

public class SignUP_Test {

	
	@Test(priority = 1 , groups = {"regression"})
	void signUpByEmail() {
		System.out.println("This is signUp by Email");
	}
	
	
	@Test(priority = 2 , groups = {"regression"})
	void signUpByFacebook() {
		System.out.println("This is signUp By Facebook");
	}
	
	
	@Test(priority = 3 , groups = {"regression"})
	void signUpByInstagram() {
		System.out.println("This is signUp by Instagram");
}
	
}
