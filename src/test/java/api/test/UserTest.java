package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.payload.User;
import io.restassured.response.Response;
import api.endpoints.UserEndPoints; // <-- needed

public class UserTest {

	Faker faker;
	User user;
	public static Logger logger;

	@BeforeClass
	public void setupData() {
		
		System.setProperty("log4j.configurationFile", "src/test/resources/log4j2.xml");
		
		faker = new Faker();
		user = new User();
		
		logger = LogManager.getLogger(this.getClass());
		// Set random values using Faker
		user.setId(faker.number().numberBetween(1, 1000));
		user.setUsername(faker.name().username());
		user.setFirstName(faker.name().firstName());
		user.setLastName(faker.name().lastName());
		user.setEmail(faker.internet().emailAddress());
		user.setPassword(faker.internet().password(8, 12));
		user.setPhone(faker.phoneNumber().cellPhone());
		// user.setUserStatus(faker.number().numberBetween(0, 1));
	}

	@Test(priority = 1)
	public void testPostUser() {
		
		System.out.println(System.getProperty("log4j.configurationFile"));
		System.out.println("User Creating");
		logger.info("User Creating");
		Response response = UserEndPoints.createUser(user);
		System.out.println("Response Code: " + response.getStatusCode());
		System.out.println("Response Body: " + response.asPrettyString());
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("User Created");
	}

	@Test(priority = 2)
	public void testGetUserByName() {
		logger.info("User get");
		Response response = UserEndPoints.readUser(this.user.getUsername());
		System.out.println("Response Code: " + response.getStatusCode());
		System.out.println("Response Body: " + response.asPrettyString());
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("User get done");
	}

	@Test(priority = 3)
	public void testUpdateUserByName() {
		logger.info("User update ");
		user.setFirstName(faker.name().firstName());
		user.setLastName(faker.name().lastName());
		user.setEmail(faker.internet().emailAddress());
		Response response = UserEndPoints.updateUser(this.user.getUsername(), user);
		response.then().log().body();

		System.out.println("Response Code: " + response.getStatusCode());
		System.out.println("Response Body: " + response.asPrettyString());

		Response responseafterUpdating = UserEndPoints.readUser(this.user.getUsername());
		System.out.println("responseafterUpdating " + responseafterUpdating.asPrettyString());
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("User updated ");
	}

	@Test(priority = 4)
	public void testDeleteUserByName() {
		logger.info("User deleting ");
		Response response = UserEndPoints.deleteUser(this.user.getUsername());
		System.out.println("Response Code: " + response.getStatusCode());
		System.out.println("Response Body: " + response.asPrettyString());
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("User deleted");
	}

}
