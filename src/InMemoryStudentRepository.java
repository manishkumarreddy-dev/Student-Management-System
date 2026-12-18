import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Implements the StudentRepository interface using an ArrayList.
 * The list is private (encapsulation) and findAll() returns a read-only copy,
 * so no outside code can change the list directly.
 */
public class InMemoryStudentRepository implements StudentRepository {

    private final List<Student> students = new ArrayList<>();

    @Override
    public void add(Student student) {
        if (findByRollNo(student.getRollNo()).isPresent()) {
            throw new IllegalArgumentException("Roll number " + student.getRollNo() + " already exists.");
        }
        students.add(student);
    }

    @Override
    public Optional<Student> findByRollNo(String rollNo) {
        return students.stream()
                .filter(s -> s.getRollNo().equalsIgnoreCase(rollNo))
                .findFirst();
    }

    @Override
    public List<Student> findAll() {
        return Collections.unmodifiableList(new ArrayList<>(students));
    }

    @Override
    public boolean delete(String rollNo) {
        return students.removeIf(s -> s.getRollNo().equalsIgnoreCase(rollNo));
    }
}
