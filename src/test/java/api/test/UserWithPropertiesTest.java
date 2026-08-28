package api.test;

import api.endpoints.UserEndPointsProperties;
import com.github.javafaker.Faker;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pojo.User;

public class UserWithPropertiesTest {

    User payload;
    Faker faker;
    public Logger logger;

    @BeforeClass
    public void setup(){
        faker = new Faker();
        payload = new User();

        payload.setId(faker.idNumber().hashCode());
        payload.setUsername(faker.name().username());
        payload.setFirstName(faker.name().firstName());
        payload.setLastName(faker.name().lastName());
        payload.setEmail(faker.internet().safeEmailAddress());
        payload.setPassword(faker.internet().password(5,10));
        payload.setPhone(faker.phoneNumber().cellPhone());

        //LOGGING
        logger = LogManager.getLogger(this.getClass());
    }

    @Test(priority = 1)
    public void testCreateUser(){
        logger.info("Creating user...");
        Response response = UserEndPointsProperties.createUser(payload);
        logger.info("Response status code: {}", response.getStatusCode());
        logger.debug("Response body: {}", response.asPrettyString());
        Assert.assertEquals(response.getStatusCode(),200);
        logger.info("User created...");
    }

    @Test(priority = 2)
    public void testGetUserByUsername(){
        logger.info("Getting user...");
        Response response = UserEndPointsProperties.getUser(payload.getUsername());
        logger.info("Response status code: {}", response.getStatusCode());
        logger.debug("Response body: {}", response.asPrettyString());
        Assert.assertEquals(response.getStatusCode(),200);
        logger.info("User gotten...");
    }

    @Test(priority = 3)
    public void testUpdateUser(){
        logger.info("Updating user...");
        payload.setLastName("Gonzalez");
        Response response = UserEndPointsProperties.updateUser(payload.getUsername(), payload);
        logger.info("Response status code: {}", response.getStatusCode());
        logger.debug("Response body: {}", response.asPrettyString());
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("User updated...");

    }

    @Test(priority = 4)
    public void testDeleteUser(){
        logger.info("Deleting user...");
        Response response = UserEndPointsProperties.deleteUser(payload.getUsername());
        logger.info("Response status code: {}", response.getStatusCode());
        logger.debug("Response body: {}", response.asPrettyString());
        Assert.assertEquals(response.getStatusCode(), 200);
        logger.info("User deleted...");
    }



}
