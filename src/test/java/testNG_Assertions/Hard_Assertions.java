package testNG_Assertions;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Hard_Assertions {

	@Test
	void xyz() {
		//Assert.assertEquals("xyz", "xyz");
		//Assert.assertEquals("1223", 1223);
		//Assert.assertNotEquals(123, 123);
		//Assert.assertTrue(1==2);
		//Assert.assertFalse(1==2);
		Assert.fail();
	}
}
