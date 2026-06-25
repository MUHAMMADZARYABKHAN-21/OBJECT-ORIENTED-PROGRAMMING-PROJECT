/**
 * User (ABSTRACT BASE CLASS)
 * --------------------------
 * Demonstrates:
 *   - ABSTRACTION  : declared 'abstract', cannot be instantiated directly.
 *                    Defines WHAT every user must do without saying HOW.
 *   - ENCAPSULATION: all fields are private and exposed only through
 *                    getters/setters with validation.
 *   - POLYMORPHISM : declares abstract methods that subclasses override.
 *
 * Both Client and Freelancer inherit from this class (INHERITANCE).
 */
public abstract class User {

    // ---- ENCAPSULATED (private) DATA ----
    private String username;
    private String password;
    private String fullName;
    private String email;

    /** Constructor — called by subclasses via super(...). */
    public User(String username, String password, String fullName, String email) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
    }

    // ---- GETTERS / SETTERS (controlled access to private data) ----
    public String getUsername()  { return username; }
    public String getPassword()  { return password; }
    public String getFullName()  { return fullName; }
    public String getEmail()     { return email; }

    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setEmail(String email)       { this.email = email; }
    public void setPassword(String password) { this.password = password; }

    // ---- ABSTRACT METHODS (each subclass MUST provide its own version) ----

    /** Returns the role name, e.g. "Client" or "Freelancer". (POLYMORPHISM) */
    public abstract String getRole();

    /** A short welcome / summary line shown on the dashboard. (POLYMORPHISM) */
    public abstract String getDashboardSummary();

    /** Converts this user to a single line for FILE HANDLING (saving). */
    public abstract String toFileString();
}
