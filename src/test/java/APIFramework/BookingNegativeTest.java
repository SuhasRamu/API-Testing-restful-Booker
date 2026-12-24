
package APIFramework;

import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class BookingNegativeTest extends BaseTest {

    @Test
    public void verifyAllNegativeScenarios() {

        SoftAssert softAssert = new SoftAssert();

        System.out.println("========== NEGATIVE API TESTING ==========");

        // 1. Invalid booking ID - GET
        Response invalidIdResponse =
                BookingClient.getBooking(-999999);

        System.out.println("1. Invalid Booking ID: "
                + invalidIdResponse.getStatusCode());

        softAssert.assertEquals(
                invalidIdResponse.getStatusCode(),
                404,
                "Invalid booking ID should return 404"
        );

        // 2. Invalid authentication token - PUT
        BookingDates dates = new BookingDates(
                "2026-12-20",
                "2026-12-25"
        );

        Booking booking = new Booking(
                "Test",
                "User",
                1500,
                true,
                dates,
                "Breakfast"
        );

        Response invalidPutResponse =
                given()
                        .spec(BaseClient.requestSpec())
                        .cookie("token", "invalid_token_123")
                        .body(booking)
                        .when()
                        .put("/booking/1");

        System.out.println("2. Invalid Token - PUT: "
                + invalidPutResponse.getStatusCode());

        softAssert.assertEquals(
                invalidPutResponse.getStatusCode(),
                403,
                "Invalid token should reject PUT"
        );

        // 3. Invalid authentication token - PATCH
        Response invalidPatchResponse =
                given()
                        .spec(BaseClient.requestSpec())
                        .cookie("token", "invalid_token_123")
                        .body(Map.of("lastname", "Updated"))
                        .when()
                        .patch("/booking/1");

        System.out.println("3. Invalid Token - PATCH: "
                + invalidPatchResponse.getStatusCode());

        softAssert.assertEquals(
                invalidPatchResponse.getStatusCode(),
                403,
                "Invalid token should reject PATCH"
        );

        // 4. Invalid authentication token - DELETE
        Response invalidDeleteResponse =
                given()
                        .spec(BaseClient.requestSpec())
                        .cookie("token", "invalid_token_123")
                        .when()
                        .delete("/booking/1");

        System.out.println("4. Invalid Token - DELETE: "
                + invalidDeleteResponse.getStatusCode());

        softAssert.assertEquals(
                invalidDeleteResponse.getStatusCode(),
                403,
                "Invalid token should reject DELETE"
        );

        // 5. Missing required fields - POST
        Response missingFieldsResponse =
                given()
                        .spec(BaseClient.requestSpec())
                        .body(Map.of("firstname", "Test"))
                        .when()
                        .post("/booking");

        System.out.println("5. Missing Fields - POST: "
                + missingFieldsResponse.getStatusCode());

        // 6. Invalid data types - POST
        String invalidDataBody = """
                {
                    "firstname": "Test",
                    "lastname": "User",
                    "totalprice": "invalid_price",
                    "depositpaid": "not_boolean",
                    "bookingdates": {
                        "checkin": "2026-12-20",
                        "checkout": "2026-12-25"
                    }
                }
                """;

        Response invalidDataResponse =
                given()
                        .spec(BaseClient.requestSpec())
                        .body(invalidDataBody)
                        .when()
                        .post("/booking");

        System.out.println("6. Invalid Data Types - POST: "
                + invalidDataResponse.getStatusCode());

        // 7. Malformed JSON - POST
        String malformedJson = """
                {
                    "firstname": "Test",
                    "lastname": """;

        Response malformedJsonResponse =
                given()
                        .spec(BaseClient.requestSpec())
                        .body(malformedJson)
                        .when()
                        .post("/booking");

        System.out.println("7. Malformed JSON - POST: "
                + malformedJsonResponse.getStatusCode());

        System.out.println("========== NEGATIVE TESTING COMPLETED ==========");

        // Report all assertion failures together
        softAssert.assertAll();
    }
}
