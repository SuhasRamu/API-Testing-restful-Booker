package APIFramework;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthClient {

    public static String generateToken() {

        String requestBody = """
                {
                    "username": "%s",
                    "password": "%s"
                }
                """.formatted(
                ConfigManager.getProperty("username"),
                ConfigManager.getProperty("password")
        );

        Response response =
                given()
                        .spec(BaseClient.requestSpec())
                        .body(requestBody)
                        .when()
                        .post("/auth");

        if (response.getStatusCode() != 200) {
            throw new RuntimeException(
                    "Authentication failed: " + response.asString()
            );
        }

        String token = response.path("token");

        if (token == null || token.isBlank()) {
            throw new RuntimeException(
                    "Authentication response did not contain a token"
            );
        }

        return token;
    }
}