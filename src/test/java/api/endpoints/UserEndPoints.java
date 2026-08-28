package api.endpoints;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import pojo.User;

import static io.restassured.RestAssured.*;

public class UserEndPoints {

    public static Response createUser(User payload){
        Response response = given().log().all()
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post(Routes.postUrl);
        return response;
    }

    public static Response getUser(String userName){
        Response response = given()
                .pathParam("username", userName)
                .when()
                .get(Routes.getUrl);
        return response;
    }

    public static Response updateUser(String userName, User payload){
        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("username", userName)
                .body(payload)
                .when()
                .put(Routes.putUrl);
        return response;
    }

    public static Response deleteUser(String userName){
        Response response = given()
                .pathParam("username", userName)
                .when()
                .delete(Routes.deleteUrl);
        return response;
    }
}
