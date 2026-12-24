package APIFramework;

import io.restassured.response.Response;
import java.util.Map;
import static io.restassured.RestAssured.given;

public class BookingClient {

    // POST: Create a new booking
    public static Response createBooking(Booking booking) {

        Response response =
                given()
                        .spec(BaseClient.requestSpec())
                        .body(booking)
                        .when()
                        .post("/booking");

        return response;
    }

    // GET: Retrieve a booking using its ID
    public static Response getBooking(int bookingId) {

        Response response =
                given()
                        .spec(BaseClient.requestSpec())
                        .when()
                        .get("/booking/" + bookingId);

        return response;
    }
    // PUT: Update complete booking
    public static Response updateBooking(int bookingId, Booking booking) {

        Response response =
                given()
                        .spec(BaseClient.requestSpec())
                        .cookie("token", AuthManager.getToken())
                        .body(booking)
                        .when()
                        .put("/booking/" + bookingId);

        return response;
    }

    // PATCH: Update selected booking fields
    public static Response patchBooking(
            int bookingId,
            Map<String, Object> updates) {

        Response response =
                given()
                        .spec(BaseClient.requestSpec())
                        .cookie("token", AuthManager.getToken())
                        .body(updates)
                        .when()
                        .patch("/booking/" + bookingId);

        return response;
    }

    // DELETE: Delete an existing booking
    public static Response deleteBooking(int bookingId) {

        Response response =
                given()
                        .spec(BaseClient.requestSpec())
                        .cookie("token", AuthManager.getToken())
                        .when()
                        .delete("/booking/" + bookingId);

        return response;
    }

}