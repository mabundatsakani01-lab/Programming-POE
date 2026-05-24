package poe.assignment;

/**
 * Handles validation, registration, and login logic.
 */
public class Validator {

    // -------- STORED USER DETAILS --------
    private String storedUsername;
    private String storedPassword;
    private String storedPhone;

    // -------- USERNAME VALIDATION --------
    public String validUsername(String username) {
        if (username.length() > 5) {
            return "Username must be 5 characters or less.";
        }
        if (!username.contains("_")) {
            return "Username must contain an underscore.";
        }
        return "Username valid.";
    }

    // -------- PASSWORD VALIDATION --------
    public String validPassword(String password) {
        if (password.length() < 8) {
            return "Password must be at least 8 characters.";
        }
        boolean hasUpper   = false;
        boolean hasNumber  = false;
        boolean hasSpecial = false;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } else if (Character.isDigit(ch)) {
                hasNumber = true;
            } else if (!Character.isLetterOrDigit(ch)) {
                hasSpecial = true;
            }
        }
        if (!hasUpper) {
            return "Password needs uppercase.";
        }
        if (!hasNumber) {
            return "Password needs a number.";
        }
        if (!hasSpecial) {
            return "Password needs a special character.";
        }
        return "Password valid.";
    }

    // -------- PHONE VALIDATION --------
    public String validPhone(String phone) {
        if (!phone.startsWith("+27")) {
            return "Phone number must start with +27.";
        }
        if (phone.length() != 12) {
            return "Phone number must be 12 characters long (including +27).";
        }
        return "Phone valid.";
    }

    // -------- REGISTER USER --------
    public String registerUser(String username, String password, String phone) {
        String u  = validUsername(username);
        String p  = validPassword(password);
        String ph = validPhone(phone);
        if (u.equals("Username valid.")
                && p.equals("Password valid.")
                && ph.equals("Phone valid.")) {
            storedUsername = username;
            storedPassword = password;
            storedPhone    = phone;
            return "User registered successfully.";
        }
        return u + "\n" + p + "\n" + ph;
    }

    // -------- LOGIN --------
    public boolean login(String username, String password, String phone) {
        return username.equals(storedUsername)
                && password.equals(storedPassword)
                && phone.equals(storedPhone);
    }
}