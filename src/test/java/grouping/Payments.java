package grouping;

import org.testng.annotations.Test;

public class Payments {

	@Test(priority = 1 , groups = {"sanity" ,"regression" ,"functional"})
	void  paymentInRupees() {
		System.out.println("Payment is rupees");
	}
	
	
	@Test(priority = 2, groups = {"sanity" ,"regression" ,"functional"})
	void paymentInDollars() {
		System.out.println("Payment in Dollars");
	}
	
}
