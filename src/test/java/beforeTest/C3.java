package beforeTest;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class C3 {

	@Test
	void abc() {
		System.out.println("This is abc");
	}
	
	
	
	@BeforeSuite
	void bs() {
		System.out.println("This is BeforeSuite");
	}
	
	
	@AfterSuite
	void as() {
		System.out.println("This is AfterSuite");
	}
	
}
