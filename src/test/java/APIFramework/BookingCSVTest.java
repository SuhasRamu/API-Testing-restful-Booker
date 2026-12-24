package APIFramework;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

public class BookingCSVTest extends BaseTest {

    @DataProvider(name = "csvBookingData")
    public Object[][] getCSVBookingData() throws Exception {

        List<String[]> records =
                CSVDataReader.readCSV(
                        "src/test/resources/testdata/booking-data.csv"
                );

        Object[][] data = new Object[records.size()][5];

        for (int i = 0; i < records.size(); i++) {

            data[i][0] = records.get(i)[0];
            data[i][1] = records.get(i)[1];
            data[i][2] = Integer.parseInt(records.get(i)[2]);
            data[i][3] = Boolean.parseBoolean(records.get(i)[3]);
            data[i][4] = records.get(i)[4];
        }

        return data;
    }

    @Test(dataProvider = "csvBookingData")
    public void verifyBookingCreationFromCSV(
            String firstname,
            String lastname,
            int totalprice,
            boolean depositpaid,
            String additionalneeds) {

        BookingDates dates = new BookingDates(
                "2026-12-20",
                "2026-12-25"
        );

        Booking booking = new Booking(
                firstname,
                lastname,
                totalprice,
                depositpaid,
                dates,
                additionalneeds
        );

        Response response =
                BookingClient.createBooking(booking);

        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "Booking creation failed for " + firstname
        );

        Assert.assertEquals(
                response.jsonPath().getString("booking.firstname"),
                firstname
        );

        Assert.assertEquals(
                response.jsonPath().getString("booking.lastname"),
                lastname
        );

        System.out.println(
                "CSV test passed for: " + firstname
        );
    }
}