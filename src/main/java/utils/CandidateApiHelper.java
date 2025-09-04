package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import utils.readers.PropertiesReader;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class CandidateApiHelper {

    private final String baseUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/api/v2";
    private final String token = getToken();
    public String getToken() {
        RestAssured.baseURI = baseUrl;

        Response response = RestAssured
                .given()
                .contentType("application/json")
                .body("{\"username\":\"" + PropertiesReader.pathsData.getProperty("username") + "\", \"password\":\"" + PropertiesReader.pathsData.getProperty("password") + "\"}")
                .when()
                .post("/auth/validate")
                .then()
                .statusCode(200)
                .extract().response();

        return response.jsonPath().getString("token"); // Adjust if key is different
    }
    public int createCandidate(String firstName, String lastName, String email, String vacancyId) {
        RestAssured.baseURI = baseUrl;

        Response response = given()
                .header("Authorization", "Bearer " + token)
                .contentType("application/json")
                .body(Map.of(
                        "firstName", firstName,
                        "lastName", lastName,
                        "email", email,
                        "vacancyId", vacancyId
                ))
                .when()
                .post("/recruitment/candidates")
                .then()
                .statusCode(201)
                .extract().response();

        return response.jsonPath().getInt("data.id");
    }

    public void deleteCandidate(int candidateId) {
        RestAssured.baseURI = baseUrl;

        given()
                .header("Authorization", "Bearer " + token)
                .when()
                .delete("/recruitment/candidates/" + candidateId)
                .then()
                .statusCode(204);
    }
}