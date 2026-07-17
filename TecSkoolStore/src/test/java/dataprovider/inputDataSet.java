package dataprovider;

import org.testng.annotations.DataProvider;

public class inputDataSet {
	
	@DataProvider(name = "registerData")
    public static Object[][] getRegisterData() {
        return new Object[][] {
            {"Tester A", "user1@test.com", "password1"},
           // {"Tester B", "user2@test.com", "password2"},
          //  {"Tester C", "user3@test.com", "password3"}
        };
    }
	
	@DataProvider(name = "loginData")
    public static Object[][] getLoginData() {
        return new Object[][] {
            {"Demo User","demo@tecskool.com", "Password123"},
        };
    }

}
