
package APIFramework;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class BookingPATCHTest extends BaseTest {

    @Test
    @Feature("Booking Update")
    @Story("Update partial booking details")
    @Description("Verify that a booking can be updated with partial details")
    @Severity(SeverityLevel.NORMAL)

    public void verifyPartialBookingUpdate() {

        // STEP 1: Create original booking
        BookingDates dates = new BookingDates(
                "2026-12-20",
                "2026-12-25"
        );

        Booking booking = new Booking(
                "suhas",
                "Harsha",
                1500,
                true,
                dates,
                "Breakfast"
        );

        // STEP 2: Create booking using POST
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

        // STEP 4: Prepare partial update
        Map<String, Object> updates = Map.of(
                "lastname", "Tavane",
                "totalprice", 2500
        );

        // STEP 5: Send PATCH request
        Response patchResponse =
                BookingClient.patchBooking(bookingId, updates);

        Assert.assertEquals(
                patchResponse.getStatusCode(),
                200,
                "Partial booking update failed"
        );

        System.out.println("PATCH request successful.");

        // STEP 6: Retrieve booking using GET
        Response getResponse =
                BookingClient.getBooking(bookingId);

        Assert.assertEquals(
                getResponse.getStatusCode(),
                200
        );

        // STEP 7: Validate updated fields
        Assert.assertEquals(
                getResponse.jsonPath().getString("lastname"),
                "Tavane"
        );

        Assert.assertEquals(
                getResponse.jsonPath().getInt("totalprice"),
                2500
        );

        // STEP 8: Validate unchanged fields
        Assert.assertEquals(
                getResponse.jsonPath().getString("firstname"),
                "suhas"
        );

        Assert.assertTrue(
                getResponse.jsonPath().getBoolean("depositpaid")
        );

        Assert.assertEquals(
                getResponse.jsonPath().getString("additionalneeds"),
                "Breakfast"
        );

        System.out.println("Updated and unchanged fields verified successfully.");
    }
}
