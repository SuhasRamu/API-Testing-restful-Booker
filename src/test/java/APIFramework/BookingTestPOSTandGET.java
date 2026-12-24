
package APIFramework;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingTestPOSTandGET extends BaseTest {

    @Test
    public void verifyCreateAndGetBooking() {

        // Create booking dates
        BookingDates dates = new BookingDates(
                "2026-12-20",
                "2026-12-25"
        );

        // Create booking request object
        Booking booking = new Booking(
                "suhas",
                "R",
                1500,
                true,
                dates,
                "Breakfast"
        );

        // POST: Create booking
        Response createResponse =
                BookingClient.createBooking(booking);

        Assert.assertEquals(
                createResponse.getStatusCode(),
                200,
                "Booking creation failed"
        );

        // Extract generated booking ID
        int bookingId = createResponse.jsonPath()
                .getInt("bookingid");

        Assert.assertTrue(bookingId > 0);

        System.out.println("Created Booking ID: " + bookingId);

        // GET: Retrieve the created booking
        Response getResponse =
                BookingClient.getBooking(bookingId);

        Assert.assertEquals(
                getResponse.getStatusCode(),
                200,
                "Booking retrieval failed"
        );

        // Validate response data
        Assert.assertEquals(
                getResponse.jsonPath().getString("firstname"),
                "suhas"
        );

        Assert.assertEquals(
                getResponse.jsonPath().getString("lastname"),
                "R"
        );

        Assert.assertEquals(
                getResponse.jsonPath().getInt("totalprice"),
                1500
        );

        Assert.assertEquals(
                getResponse.jsonPath().getBoolean("depositpaid"),
                true
        );

        Assert.assertEquals(
                getResponse.jsonPath().getString("bookingdates.checkin"),
                "2026-12-20"
        );

        System.out.println("Booking retrieved and validated successfully.");
    }
}
