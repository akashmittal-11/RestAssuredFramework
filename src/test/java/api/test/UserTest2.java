package api.test;

import static org.testng.Assert.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints2;
import api.payloads.User;
import io.restassured.response.Response;

public class UserTest2 {
	
	User userPayloads = new User();
	Faker fake = new Faker();
	public Logger logger;

	
	public User setup() {
		
		int id = fake.idNumber().hashCode();
		String username = fake.name().username();
		String firstname = fake.name().firstName();
		String lastname = fake.name().lastName();
		String email = fake.internet().emailAddress();
		String password = fake.internet().password();
		String phone = fake.phoneNumber().cellPhone();
		int status = fake.number().numberBetween(0, 2);
				
		userPayloads.setId(id);
		userPayloads.setUsername(username);
		userPayloads.setFirstName(firstname);
		userPayloads.setLastName(lastname);
		userPayloads.setEmail(email);
		userPayloads.setPassword(password);
		userPayloads.setPhone(phone);
		userPayloads.setUserStatus(status);
		
		//initiate the logs
		
		logger = LogManager.getLogger(UserTest2.class);
		
		return userPayloads;
	}
	
	@Test(priority=1)
	void createUser() {
		
		User userPlayloads = setup();
		logger.info("*********** Creating User ***********");
        Response res = UserEndpoints2.createUser(userPlayloads);
		
		res.then().log().all();
		int code = res.getStatusCode();
		assertEquals(code, 200);
		logger.info("*********** User Created ***********");

	}
	
	
	@Test(priority=2)
	void getTestUser() {
		
		logger.info("*********** Getting User Details ***********");

		Response res = UserEndpoints2.getUser(this.userPayloads.getUsername());
		
		Assert.assertEquals(res.getStatusCode(), 200);
		
		res.then().log().all();
		logger.info("*********** Fetched User ***********");

	}
	
	@Test(priority=3)
	void updateUser() {
		 
		logger.info("*********** Updating User ***********");

		String firstname = fake.name().firstName();
		String lastname = fake.name().lastName();
		String email = fake.internet().emailAddress();
		userPayloads.setFirstName(firstname);
		userPayloads.setLastName(lastname);
		userPayloads.setEmail(email);
		
		Response res = UserEndpoints2.updateUser(this.userPayloads.getUsername(),userPayloads);
		Assert.assertEquals(res.getStatusCode(), 200);
		logger.info("*********** User is updated ***********");

	}
	
	
	@Test(priority = 4)
	void deleteUser() {
		
		logger.info("*********** Deleting User ***********");

		Response res = UserEndpoints2.deleteUser(this.userPayloads.getUsername());
		Assert.assertEquals(res.getStatusCode(), 200);
		logger.info("*********** User is Deleted ***********");
	}
	

	List<User> usersList = new ArrayList<User>();

	@Test(priority=5)
	void createUserWithList() {	
				
		for(int i = 0; i<=5;i++) {
			
			User user = setup();
			usersList.add(user);
		}
		
		logger.info("*********** Creating User ***********");
        Response res = UserEndpoints2.createUserWithList(usersList);
		
		res.then().log().body();
		int code = res.getStatusCode();
		assertEquals(code, 200);
		logger.info("*********** User Created ***********");
	}
	
	@Test(priority=6,dependsOnMethods = "createUserWithList")
	void getUsersList() {
		
		for(User user:usersList) {
			
			Response res = UserEndpoints2.getUser(user.getUsername());
			
			Assert.assertEquals(res.getStatusCode(), 200);
			
			Assert.assertEquals(res.jsonPath().getString("username"), user.getUsername());
			
		}
	}
	
	User[]usersArray = new User[5];

	@Test(priority=7)
	void createUserWithArray() {
				
		for(int i = 0; i<usersArray.length;i++) {
			
			User user = setup();
			usersArray[i] = user;
		}
		
		logger.info("*********** Creating User ***********");
        Response res = UserEndpoints2.createUserWithArray(usersArray);
		
		res.then().log().body();
		int code = res.getStatusCode();
		assertEquals(code, 200);
		logger.info("*********** User Created ***********");
	}
	
	@Test(priority=8,dependsOnMethods = "createUserWithArray")
	void getUsersArrayList() {
		
		for(User user:usersArray) {
			
			Response res = UserEndpoints2.getUser(user.getUsername());
			
			Assert.assertEquals(res.getStatusCode(), 200);
			
			Assert.assertEquals(res.jsonPath().getString("username"), user.getUsername());
			
		}
	}
	
	@Test(priority=9)
	void loginUser() {
		String username =  fake.name().username();
		String password = fake.internet().password();
		Response res = UserEndpoints2.loginUser(username,password);
		Assert.assertEquals(res.getStatusCode(), 200);
		String msg = res.jsonPath().getString("message");
		Assert.assertTrue(msg.contains("logged in user session"));
	}


}
