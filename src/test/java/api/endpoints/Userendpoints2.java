package api.endpoints;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;
public class Userendpoints2 {

	
	
	static ResourceBundle getURL()
	{ResourceBundle routes=ResourceBundle.getBundle("routes"); 
	return routes;}
	
	
	public static Response  createuser(User payload)
	{
		
	String	post_url=getURL().getString("post_url");
		
		
		
		
		Response response=given()
	.contentType(ContentType.JSON)
	
	.accept(ContentType.JSON)
	
	.body(payload)
	
	.when()
	.post(post_url);
	
	return response;
	}
	
	
	public static Response getuser(String userName)

	{
		String	get_url=getURL().getString("get_url");
	Response response=given()	
		
		.pathParam("username", userName)
		
		.when()
		.get(get_url);
		
		return response;
		
		
		
	}
	
	
	
	
	
	public static Response updateuser(String userName,User payload)	
	{
		String	put_url=getURL().getString("put_url");
		Response response=given()
				.contentType(ContentType.JSON)
				.accept( ContentType.JSON)
				.pathParam("username",userName)
				.body(payload)
				
				
				
				.when()
		.put(put_url);
		
		
		
		
		
		return response;
	}
		
	public static  Response deleteuser(String userName)	
		
	{
		String	delete_url=getURL().getString("delete_url");
		Response response =given()
		.pathParam("username", userName)
		.when()
		
		.delete(delete_url);
		
		return response;
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
