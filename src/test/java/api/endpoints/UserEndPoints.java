package api.endpoints;

import static io.restassured.RestAssured.given;



import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints {

	
	public static Response CreateUser(User payload){
		Response response = given()
		  .contentType(ContentType.JSON).accept(ContentType.JSON).body(payload)
		.when()
		  .post(Routes.posturl);
		return response;
	}
	
    public static Response ReadUser(String userName){
		Response response = given()
	      .pathParam("username", userName)
		.when()
		  .get(Routes.geturl);
		
		return response;
	}
    
    public static Response UpdateUser(String userName, User payload){
		Response response = given()
		  .contentType(ContentType.JSON).accept(ContentType.JSON).pathParam("username", userName).body(payload)
		.when()
		  .put(Routes.updateurl);
		return response;
	}
    
    public static Response DeleteUser(String userName){
		Response response = given()
	      .pathParam("username", userName)
		.when()
		  .delete(Routes.deleteurl);
		
		return response;
	}
}
