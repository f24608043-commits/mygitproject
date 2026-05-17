import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PasswordReset {
    private static Map<String, ResetToken> resetTokens = new HashMap<>();
    
    static class ResetToken {
        String token;
        String email;
        long expiryTime;
        
        ResetToken(String token, String email, long expiryTime) {
            this.token = token;
            this.email = email;
            this.expiryTime = expiryTime;
        }
    }
    
    public static String generateResetToken(String email) {
        String token = UUID.randomUUID().toString();
        long expiryTime = Instant.now().getEpochSecond() + 3600;
        resetTokens.put(token, new ResetToken(token, email, expiryTime));
        System.out.println("Reset token generated for: " + email);
        return token;
    }
    
    public static boolean validateResetToken(String token) {
        if (!resetTokens.containsKey(token)) {
            return false;
        }
        ResetToken rt = resetTokens.get(token);
        boolean isValid = Instant.now().getEpochSecond() < rt.expiryTime;
        if (isValid) {
            System.out.println("Token validated for: " + rt.email);
        } else {
            System.out.println("Token expired");
        }
        return isValid;
    }
    
    public static void resetPassword(String token, String newPassword) {
        if (validateResetToken(token)) {
            ResetToken rt = resetTokens.get(token);
            System.out.println("Password reset successful for: " + rt.email);
            resetTokens.remove(token);
        } else {
            System.out.println("Password reset failed: Invalid or expired token");
        }
    }
    
    public static void main(String[] args) {
        String email = "user@example.com";
        String token = generateResetToken(email);
        
        if (validateResetToken(token)) {
            resetPassword(token, "newSecurePassword123");
        }
    }
}
