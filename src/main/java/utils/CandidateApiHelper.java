package utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import utils.readers.PropertiesReader;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class CandidateApiHelper {
    public CandidateApiHelper() {
    }

    static {
        RestAssured.baseURI = PropertiesReader.pathsData.getProperty("url");
    }

    public static int addCandidate(String sessionCookie) throws InterruptedException {
        Map<String, Object> candidatePayload = new HashMap<>();
        candidatePayload.put("firstName", "Eslam");
        candidatePayload.put("middleName", null);
        candidatePayload.put("lastName", "Khaled");
        candidatePayload.put("email", "hybrid.user@test.com");
        candidatePayload.put("contactNumber", null);
        candidatePayload.put("keywords", null);
        candidatePayload.put("comment", null);
        candidatePayload.put("dateOfApplication", "2025-09-05");
        candidatePayload.put("consentToKeepData", false);
        candidatePayload.put("vacancyId", 5);

        Response createResponse = given()
                .contentType(ContentType.JSON)
                .cookie("orangehrm", sessionCookie)
                .body(candidatePayload)
                .when()
                .post("/web/index.php/api/v2/recruitment/candidates")
                .then()
                .statusCode(200)
                .extract().response();

        int candidateId = createResponse.jsonPath().getInt("data.id");
        Thread.sleep(4000);
        return candidateId;
    }

    public static void deleteCandidate(String sessionCookie, int candidateId) {
        Map<String, Object> deletePayload = new HashMap<>();
        deletePayload.put("ids", new int[]{candidateId});

        given()
                .contentType(ContentType.JSON)
                .cookie("orangehrm", sessionCookie)
                .body(deletePayload)
                .when()
                .delete("/web/index.php/api/v2/recruitment/candidates")
                .then()
                .statusCode(200);
    }
}
