
package APIFramework;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class BookingResponseValidationTest extends BaseTest {

    @Test
    public void validateCompleteBookingResponse() {

        // STEP 1: Prepare booking request
        BookingDates dates = new BookingDates(
                "2026-12-20",
                "2026-12-25"
        );

        Booking booking = new Booking(
                "suhas",
                "Sharma",
                1500,
                true,
                dates,
                "Breakfast"
        );

        // STEP 2: Send POST request and capture response
        Response response =
                BookingClient.createBooking(booking);

        // 1. STATUS CODE VALIDATION
        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Incorrect status code"
        );

        // 2. RESPONSE BODY VALIDATION
        Assert.assertNotNull(
                response.getBody(),
                "Response body should not be null"
        );

        Assert.assertTrue(
                response.asString().contains("bookingid"),
                "Response should contain bookingid"
        );

        // 3. JSON FIELD VALIDATION
        Assert.assertTrue(
                response.jsonPath().getInt("bookingid") > 0,
                "Booking ID should be greater than zero"
        );

        Assert.assertEquals(
                response.jsonPath().getString("booking.firstname"),
                "suhas"
        );

        Assert.assertEquals(
                response.jsonPath().getString("booking.lastname"),
                "Sharma"
        );

        Assert.assertEquals(
                response.jsonPath().getInt("booking.totalprice"),
                1500
        );

        Assert.assertTrue(
                response.jsonPath().getBoolean("booking.depositpaid")
        );

        // 4. HEADER VALIDATION
        String contentType = response.getHeader("Content-Type");

        Assert.assertNotNull(
                contentType,
                "Content-Type header should exist"
        );

        Assert.assertTrue(
                contentType.toLowerCase().contains("application/json"),
                "Response should have JSON content type"
        );

        // 5. RESPONSE TIME VALIDATION
        long responseTime = response.getTime();

        Assert.assertTrue(
                responseTime < 10000,
                "Response time exceeded 10 seconds"
        );

        System.out.println("Response Time: " + responseTime + " ms");

        // 6. JSON SCHEMA VALIDATION
        response.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath(
                        "booking-create-schema.json"
                ));

        System.out.println("All six response validations passed.");
    }
}
