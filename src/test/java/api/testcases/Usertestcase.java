package api.testcases;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.Userendpoints;
import api.endpoints.Userendpoints2;
import api.payload.User;
import io.restassured.response.Response;

public class Usertestcase {

	Faker faker;
	User userpayload;
	public Logger logger;
	
	@BeforeClass 
	public void setup()
	{
		
	faker=new Faker()	;
	userpayload=new User();	
	
	userpayload.setId(faker.idNumber().hashCode());
	userpayload.setUsername(faker.name().username());
	userpayload.setFirstName(faker.name().firstName());
	userpayload.setLastName(faker.name().lastName());
	userpayload.setEmail(faker.internet().emailAddress());
	userpayload.setPassword(faker.internet().password(5,10));
	userpayload.setPhone(faker.phoneNumber().phoneNumber());
	
	logger=LogManager.getLogger(this.getClass());
	
	}
	@Test(priority=1)
	public void testpostuser()
	
	{
		logger.info("*********create started******");
		
		
		Response  response=Userendpoints2.createuser(userpayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(),200);
		logger.info("*********create finished******");
	}
	
	@Test(priority=2)
	public void testgetuser()
	
	{logger.info("*********get started******");
		Response response=Userendpoints2.getuser(this.userpayload.getUsername());
		
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("*********get finished******");
	}	
		
	@Test(priority=3)	
		
	public void updatetestuser()	
		
	{
		userpayload.setFirstName(faker.name().firstName());
		userpayload.setLastName(faker.name().lastName());
		userpayload.setEmail(faker.internet().emailAddress());
		logger.info("*********update started******");
		Response response=Userendpoints2.updateuser(this.userpayload.getUsername(), userpayload);
		
		
		
	response.then().log().body();	
	logger.info("*********update finished******");
		
	Response updatedresponse=Userendpoints2.getuser(this.userpayload.getUsername());
	
	updatedresponse.then().log().all();
	Assert.assertEquals(updatedresponse.getStatusCode(), 200);
	}

	/*@Test(priority=4)
	
	public void deletetestuser()
	
	{Response response=Userendpoints2.deleteuser(this.userpayload.getUsername());
	Assert.assertEquals(response.getStatusCode(),200);
	}*/
	
	
	
	
	
	
	
	
	
	
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

