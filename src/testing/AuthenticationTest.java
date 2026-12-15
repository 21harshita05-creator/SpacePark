package testing;

import java.util.Scanner;
import model.Admin;
import model.Customer;
import model.User;
import service.AuthenticationService;

public class AuthenticationTest {
    public static boolean testAdminLogin() {
        AuthenticationService auth = new AuthenticationService();
        try {
            User user = auth.loginUser(new Scanner("admin@spacepark.com\nadmin123\n"));
            return user instanceof Admin;
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean testCustomerRegistration() {
        AuthenticationService auth = new AuthenticationService();
        auth.registerUser(new Scanner("Test Customer\ntest@example.com\nsecret1\n9876543210\n"));
        for (User user : auth.getAllUsers()) {
            if (user instanceof Customer && user.getEmail().equals("test@example.com")) return true;
        }
        return false;
    }
}
