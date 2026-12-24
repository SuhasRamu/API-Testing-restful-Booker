
package APIFramework;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import static org.hamcrest.Matchers.lessThan;

public class BaseClient {

    // Common request specification

    public static RequestSpecification requestSpec() {

        return new RequestSpecBuilder()
                .setBaseUri(ConfigManager.getProperty("base.url"))
                .setContentType("application/json")
                .setAccept("application/json")
                .addFilter(new AllureRestAssured())
                .build();
    }
    // Common response specification
    public static ResponseSpecification responseSpec() {

        return new ResponseSpecBuilder()

                .expectContentType("application/json")

                .expectResponseTime(lessThan(10000L))

                .build();
    }
}
