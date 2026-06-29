package beforeTest;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class c1 {

	
	@Test
	void xyz() {
		System.out.println("This is xyz");
	}
	
	@BeforeTest
	void bt() {
		System.out.println("This is Before Test");
	}
}
