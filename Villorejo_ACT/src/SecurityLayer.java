import javax.swing.*;

public class SecurityLayer {

    public boolean passwordCheck(String password) {
        return password.equals("1234");
    }

    public boolean twoFactorCheck(String code) {
        return code.equals("0000");
    }

    public boolean intrusionDetection(String action) {
        // Blocks suspicious actions from low roles
        return action.toLowerCase().contains("delete")
               || action.toLowerCase().contains("shutdown");
    }
}
