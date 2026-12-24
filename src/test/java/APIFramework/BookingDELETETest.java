
package APIFramework;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingDELETETest extends BaseTest {

    @Test
    public void verifyBookingDeletion() {

        // STEP 1: Prepare booking
        BookingDates dates = new BookingDates(
                "2026-12-20",
                "2026-12-25"
        );

        Booking booking = new Booking(
                "suhas",
                "R",
                1500,
                true,
                dates,
                "Breakfast"
        );

        // STEP 2: Create booking
        Response createResponse =
                BookingClient.createBooking(booking);

        Assert.assertEquals(
                createResponse.getStatusCode(),
                200,
                "Booking creation failed"
        );

        // STEP 3: Extract booking ID
        int bookingId =
                createResponse.jsonPath().getInt("bookingid");

        Assert.assertTrue(bookingId > 0);

        System.out.println("Created Booking ID: " + bookingId);

        // STEP 4: Delete booking
        Response deleteResponse =
                BookingClient.deleteBooking(bookingId);

        Assert.assertEquals(
                deleteResponse.getStatusCode(),
                201,
                "Booking deletion failed"
        );

        System.out.println("Booking deleted successfully.");

        // STEP 5: Verify booking no longer exists
        Response getResponse =
                BookingClient.getBooking(bookingId);

        Assert.assertEquals(
                getResponse.getStatusCode(),
                404,
                "Deleted booking should not be retrievable"
        );

        System.out.println("Verified: Deleted booking returns 404.");
    }
}
