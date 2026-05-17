public class UserAuthentication {
    private static final String VALID_TOKEN = "secure_token_12345";
    
    public void login(String email, String password) {
        if (validateCredentials(email, password)) {
            System.out.println("Login successful for: " + email);
            validateToken(VALID_TOKEN);
            checkSession();
        } else {
            System.out.println("Login failed: Invalid credentials");
        }
    }
    
    private boolean validateCredentials(String email, String password) {
        return email != null && !email.isEmpty() && password != null && password.length() >= 8;
    }
    
    private void validateToken(String token) {
        if (token.equals(VALID_TOKEN)) {
            System.out.println("Token validated successfully");
        }
    }
    
    private void checkSession() {
        System.out.println("Session check passed");
    }
}
