/**
 * A custom exception, which is itself an example of inheritance:
 * it extends Java's built-in Exception class.
 */
public class StudentNotFoundException extends Exception {

    private static final long serialVersionUID = 1L;

    public StudentNotFoundException(String rollNo) {
        super("No student found with roll number " + rollNo.toUpperCase() + ".");
    }
}
