/**
 * OOP concept: ABSTRACTION + ENCAPSULATION
 *
 * Person is an abstract class. It holds what every person in the system has in common
 * (name and email) but cannot be created on its own: "new Person(...)" is not allowed.
 * Subclasses must fill in the abstract method getRole().
 *
 * The fields are private (encapsulation). Other classes can only read or change them
 * through public getters and setters, and the setters check the values first.
 */
public abstract class Person {

    private String name;
    private String email;

    protected Person(String name, String email) {
        setName(name);
        setEmail(email);
    }

    // Abstract method: every subclass must say what its role is.
    public abstract String getRole();

    // A normal method that subclasses can reuse or override.
    public String displayInfo() {
        return getRole() + ": " + name + " (" + email + ")";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().length() < 2) {
            throw new IllegalArgumentException("Name must have at least 2 characters.");
        }
        this.name = name.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || !email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new IllegalArgumentException("Invalid email address.");
        }
        this.email = email.trim().toLowerCase();
    }
}
