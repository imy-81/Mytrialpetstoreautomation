package api.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.Userendpoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DDTest {

	@Test(priority=1,dataProvider="Data",dataProviderClass=DataProviders.class)
	
	public void testpostuser(String useriD,String userName,String fnme,String lnme,String email,String pwd,String ph)
	
	{
		
		User userpayload=new User();
		
		userpayload.setId(Integer.parseInt(useriD));
		userpayload.setUsername(userName);
		userpayload.setFirstName( fnme);
		
		userpayload.setLastName( lnme);
		
		userpayload.setEmail( email);
		userpayload.setPassword( pwd);
		
		userpayload.setPhone( ph);
		Response  response=Userendpoints.createuser(userpayload);
	
		Assert.assertEquals(response.getStatusCode(),200);
	
		
	}
	
	
	@Test(priority=2,dataProvider="UserNames",dataProviderClass=DataProviders.class)
	public void testgetuser(String userName)
	
	{
		
Response response=Userendpoints.getuser(userName);
		
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
		
	}	
		
		
	@Test(priority=3,dataProvider="UserNames",dataProviderClass=DataProviders.class)
	public void deletetestuser(String userName)
	
	{
		Response response=Userendpoints.deleteuser(userName);
		
	}
	
	
	
	
}
