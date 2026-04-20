package test1;

import base.BaseTest;
import endpoints.Routes;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import payloads.UserPayload;

public class UserTest extends BaseTest {

    @Test
    public void getUser() {
        Response response = RestAssured.given()
                .header("x-api-key", "pub_54ee821632d3b0e16a19066263f2d807e010e8cbe0ea653e90cb98241c8ae6c3")
                .when()
                .get(Routes.USERS);
        System.out.println(response.asPrettyString());
    }

    @Test
    public void getSingleuser() {
        Response response = RestAssured.given()
                .header("x-api-key", "pub_54ee821632d3b0e16a19066263f2d807e010e8cbe0ea653e90cb98241c8ae6c3")
                .pathParam("id", 10)
                .when()
                .get(Routes.SINGLE_USER);
        System.out.println(response.asPrettyString());
    }

    @Test
    public void CreateUser() {
        Response response = RestAssured.given()
                .header("x-api-key", "pub_54ee821632d3b0e16a19066263f2d807e010e8cbe0ea653e90cb98241c8ae6c3")
                .contentType("application/json")
                .body(UserPayload.createuserpayload())
                .when()
                .post(Routes.USERS);
        System.out.println(response.asPrettyString());
        Assert.assertEquals(response.statusCode(), 201);
        //Assert.assertEquals(response.jsonPath().getString("name"),"lavith");

    }
    @Test
    public void UpdateUser(){
        Response response = RestAssured.given()
                .header("x-api-key", "pub_54ee821632d3b0e16a19066263f2d807e010e8cbe0ea653e90cb98241c8ae6c3")
                .contentType("application/json")
                .pathParam("id",10)
                .body(UserPayload.UpdateUserpayload())
                .when()
                .put(Routes.SINGLE_USER);

        System.out.println(response.asPrettyString());
        Assert.assertEquals(response.statusCode(), 200);
    }


    @Test
    public void patchUser() {
        Response response = RestAssured.given()
                .header("x-api-key", "pub_54ee821632d3b0e16a19066263f2d807e010e8cbe0ea653e90cb98241c8ae6c3")
                .contentType("application/json")
                .pathParam("id", 10)
                .body(UserPayload.partialUpdatePayload())
                .when()
                .patch(Routes.SINGLE_USER);

        System.out.println(response.asPrettyString());
       // Assert.assertEquals(response.statusCode(), 200);
    }

    @Test
    public void deleteUser() {
        Response response = RestAssured.given()
                .header("x-api-key", "pub_54ee821632d3b0e16a19066263f2d807e010e8cbe0ea653e90cb98241c8ae6c3")
                .pathParam("id", 10)
                .when()
                .delete(Routes.SINGLE_USER);
        System.out.println(response.asPrettyString());
        Assert.assertEquals(response.statusCode(), 204);
    }

}

