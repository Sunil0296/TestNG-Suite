package testNG_Assertions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestNG_Assertions {

	
	@Test
	void testTitle() {
		
		String expTitle = "SUNIL";
		String actualTitle = "sunil";
		
		if(expTitle.equals(actualTitle)) {
			System.out.println("test passed!");
			Assert.assertTrue(true);
		}else {
			System.out.println("Test failed!");
			Assert.assertTrue(false);

		}
		
		Assert.assertEquals(expTitle, actualTitle);
		
	}
}
