
package APIFramework;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BookingUPDATETest extends BaseTest {

    @Test
    @Feature("Booking Update")
    @Story("Update complete booking details")
    @Description("Verify that a booking can be updated with new details")
    @Severity(SeverityLevel.NORMAL)
    public void verifyCompleteBookingUpdate() {

        // STEP 1: Prepare original booking
        BookingDates originalDates = new BookingDates(
                "2026-12-20",
                "2026-12-25"
        );

        Booking originalBooking = new Booking(
                "suhas",
                "R",
                1500,
                true,
                originalDates,
                "Breakfast"
        );

        // STEP 2: Create booking using POST
        Response createResponse =
                BookingClient.createBooking(originalBooking);

        Assert.assertEquals(
                createResponse.getStatusCode(),
                200,
                "Booking creation failed"
        );

        // STEP 3: Extract booking ID
        int bookingId = createResponse.jsonPath().getInt("bookingid");

        Assert.assertTrue(bookingId > 0, "Invalid booking ID");

        System.out.println("Created Booking ID: " + bookingId);

        // STEP 4: Prepare updated booking
        BookingDates updatedDates = new BookingDates(
                "2026-12-22",
                "2026-12-28"
        );

        Booking updatedBooking = new Booking(
                "suhas",
                "ramu",
                2000,
                false,
                updatedDates,
                "Breakfast and Lunch"
        );

        // STEP 5: Update complete booking using PUT
        Response updateResponse =
                BookingClient.updateBooking(bookingId, updatedBooking);

        Assert.assertEquals(
                updateResponse.getStatusCode(),
                200,
                "Booking update failed"
        );

        System.out.println("Booking updated successfully.");

        // STEP 6: Retrieve updated booking using GET
        Response getResponse =
                BookingClient.getBooking(bookingId);

        Assert.assertEquals(
                getResponse.getStatusCode(),
                200,
                "Unable to retrieve updated booking"
        );

        // STEP 7: Validate updated values
        Assert.assertEquals(
                getResponse.jsonPath().getString("firstname"),
                "suhas"
        );

        Assert.assertEquals(
                getResponse.jsonPath().getString("lastname"),
                "ramu"
        );

        Assert.assertEquals(
                getResponse.jsonPath().getInt("totalprice"),
                2000
        );

        Assert.assertFalse(
                getResponse.jsonPath().getBoolean("depositpaid")
        );

        Assert.assertEquals(
                getResponse.jsonPath().getString("bookingdates.checkin"),
                "2026-12-22"
        );

        Assert.assertEquals(
                getResponse.jsonPath().getString("bookingdates.checkout"),
                "2026-12-28"
        );

        Assert.assertEquals(
                getResponse.jsonPath().getString("additionalneeds"),
                "Breakfast and Lunch"
        );

        System.out.println("Updated booking details verified successfully.");
    }
}
