package testNG_Assertions;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Soft_AAssertions {

	
	
	@Test
	void softassert() {
		System.out.println("testing");
		System.out.println("testing...");
		SoftAssert assert1 = new SoftAssert();
		//assert1.assertEquals(1, 1);
		assert1.assertEquals(1, 2);
		assert1.assertAll();
	}
}
