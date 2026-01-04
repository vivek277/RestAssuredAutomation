package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.payload.User;
import io.restassured.response.Response;

public class UserTest {

	Faker faker;
	User userPayLoad;
	
	
	@BeforeClass
	public void setUpData() {
		faker = new Faker();
		userPayLoad = new User();
		userPayLoad.setId(faker.idNumber().hashCode());
		userPayLoad.setUsername(faker.name().username());
		userPayLoad.setFirstName(faker.name().firstName());
		userPayLoad.setLastName(faker.name().lastName());
		userPayLoad.setEmail(faker.internet().safeEmailAddress());
		userPayLoad.setPassword(faker.internet().password(5,10));
		userPayLoad.setPhone(faker.phoneNumber().cellPhone());
	}
	
	@Test(priority=1)
	public void testPostUser() {
		Response response = UserEndPoints.CreateUser(userPayLoad);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority=2)
	public void testGetUserByName() {
		Response response = UserEndPoints.ReadUser(userPayLoad.getUsername());
		response.then().log().all();
		response.statusCode();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority=3)
	public void testUpdateUserByName() {
		
		userPayLoad.setFirstName(faker.name().firstName());
		userPayLoad.setLastName(faker.name().lastName());
		userPayLoad.setEmail(faker.internet().safeEmailAddress());
		
		Response response = UserEndPoints.UpdateUser(userPayLoad.getUsername(),userPayLoad);
        response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
		Response responseafterupdate = UserEndPoints.ReadUser(userPayLoad.getUsername());
		Assert.assertEquals(responseafterupdate.getStatusCode(), 200);
	}
	@Test(priority=4)
	public void testDeleteUserByName() {
		
		Response response = UserEndPoints.DeleteUser(userPayLoad.getUsername());
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	
}
