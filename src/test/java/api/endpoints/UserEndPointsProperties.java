package api.endpoints;

import api.utilities.ConfigReader;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojo.User;

import static io.restassured.RestAssured.given;

public class UserEndPointsProperties {

    public static Response createUser(User payload){
        Response response = given().log().all()
                .baseUri(ConfigReader.getProperty("base.url"))
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post(ConfigReader.getProperty("post.endpoint"));
        return response;
    }

    public static Response getUser(String userName){
        Response response = given()
                .baseUri(ConfigReader.getProperty("base.url"))
                .pathParam("username", userName)
                .when()
                .get(ConfigReader.getProperty("get.endpoint"));
        return response;
    }

    public static Response updateUser(String userName, User payload){
        Response response = given()
                .baseUri(ConfigReader.getProperty("base.url"))
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("username", userName)
                .body(payload)
                .when()
                .put(ConfigReader.getProperty("put.endpoint"));
        return response;
    }

    public static Response deleteUser(String userName){
        Response response = given()
                .baseUri(ConfigReader.getProperty("base.url"))
                .pathParam("username", userName)
                .when()
                .delete(ConfigReader.getProperty("delete.endpoint"));
        return response;
    }
}
