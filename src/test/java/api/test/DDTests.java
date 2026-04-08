package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DDTests {
	@Test(priority = 1, dataProvider = "AllData", dataProviderClass = DataProviders.class)
	public void testPostUser(String id, String username, String fname, String lname, String email, String password,
			String phone) {

		User user = new User();

		user.setId((int) Double.parseDouble(id));
		user.setUsername(username);
		user.setFirstName(fname);
		user.setLastName(lname);
		user.setEmail(email);
		user.setPassword(password);
		user.setPhone(String.valueOf((long) Double.parseDouble(phone)));

		Response response = UserEndPoints.createUser(user);

		System.out.println("Created User: " + username);
		Assert.assertEquals(response.getStatusCode(), 200);
	}

	@Test(priority = 2, dataProvider = "UserNames", dataProviderClass = DataProviders.class)
	public void testDeleteUser(String userName) {
		User userPayloads = new User();

		userPayloads.setUsername(userName);

		Response response = UserEndPoints.deleteUser(userName);
		System.out.println("Response Code: " + response.getStatusCode());
		System.out.println("Response Body: " + response.asPrettyString());
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
