import java.util.List;
import java.util.Optional;

/**
 * OOP concept: ABSTRACTION through an INTERFACE
 *
 * The interface only says WHAT operations exist, not HOW they work.
 * StudentManager depends on this interface, not on a concrete class, so the storage
 * could later be switched (for example to a database) without changing StudentManager.
 */
public interface StudentRepository {

    void add(Student student);

    Optional<Student> findByRollNo(String rollNo);

    List<Student> findAll();

    boolean delete(String rollNo);
}
