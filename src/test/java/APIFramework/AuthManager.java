package APIFramework;

import APIFramework.AuthClient;

public class AuthManager {

    private static String token;

    public static void initializeToken() {

        if (token == null) {
            token = AuthClient.generateToken();

            System.out.println(
                    "Authentication token generated successfully"
            );
        }
    }

    public static String getToken() {

        if (token == null) {
            throw new IllegalStateException(
                    "Token is not initialized"
            );
        }

        return token;
    }
}

