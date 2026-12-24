
package APIFramework;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthTest extends BaseTest {

    @Test
    public void verifyTokenGeneration() {

        String token = AuthManager.getToken();
        System.out.println("Token generated successfully");
        Assert.assertNotNull(token);
        Assert.assertFalse(token.isBlank());
    }
}
