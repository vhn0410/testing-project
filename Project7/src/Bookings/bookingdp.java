package Bookings;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class bookingdp {

	@DataProvider(name = "myData")
	public Object[][] myDataProvider() {
		Object[][] obj = new Object[4][2];
		
		obj[0][0] = "user1";
		obj[0][1] = "pass1";
		
		obj[1][0] = "user2";
		obj[1][1] = "pass2";
		
		obj[2][0] = "user3";
		obj[2][1] = "pass3";
		
		
		obj[3][0] = "user4";
		obj[3][1] = "pass4";
		
		return obj;
	}
	
	
	@Test(dataProvider = "myData")
	public void testcase1(String username, String password) {
		// TODO Auto-generated method stub
		System.out.println("Testcase 1 should now run for sets of users");
		System.out.println(username + ", " + password);
		

	}
}
