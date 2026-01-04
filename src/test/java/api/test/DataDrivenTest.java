package api.test;


import org.testng.annotations.Test;
import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;


public class DataDrivenTest {

	@Test(priority=1, dataProvider="ExcelData",dataProviderClass=DataProviders.class)
	public void testPostUser(String id, String username, String firstName,String lastName, String email, String password, String phone) {
		
		User userPayLoad = new User();
		
		userPayLoad.setId(Integer.parseInt(id));
		userPayLoad.setUsername(username);
		userPayLoad.setFirstName(firstName);
		userPayLoad.setLastName(lastName);
		userPayLoad.setEmail(email);
		userPayLoad.setPassword(password);
		userPayLoad.setPhone(phone);

		Response response = UserEndPoints.CreateUser(userPayLoad);
		response.then().statusCode(200);
	}
}
