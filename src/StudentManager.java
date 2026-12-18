import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Holds the business logic: adding, finding, updating, deleting and reporting.
 * It talks to storage only through the StudentRepository interface (abstraction).
 */
public class StudentManager {

    private final StudentRepository repository;

    public StudentManager(StudentRepository repository) {
        this.repository = repository;
    }

    /**
     * OOP concept: METHOD OVERLOADING (compile-time polymorphism)
     * Two methods share the name addStudent but take different parameters.
     * Java picks the right one when the code is compiled.
     */
    public Student addStudent(String name, String email, String rollNo, String department, int year, double cgpa) {
        Student student = new UndergraduateStudent(name, email, rollNo, department, year, cgpa);
        repository.add(student);
        return student;
    }

    public Student addStudent(String name, String email, String rollNo, String department, int year,
                              double cgpa, String researchTopic) {
        Student student = new PostgraduateStudent(name, email, rollNo, department, year, cgpa, researchTopic);
        repository.add(student);
        return student;
    }

    public Student findStudent(String rollNo) throws StudentNotFoundException {
        return repository.findByRollNo(rollNo)
                .orElseThrow(() -> new StudentNotFoundException(rollNo));
    }

    public List<Student> getAllStudents() {
        return repository.findAll().stream()
                .sorted(Comparator.comparing(Student::getRollNo))
                .collect(Collectors.toList());
    }

    public List<Student> getStudentsByDepartment(String department) {
        return repository.findAll().stream()
                .filter(s -> s.getDepartment().equalsIgnoreCase(department.trim()))
                .collect(Collectors.toList());
    }

    public List<Student> getTopStudents(int count) {
        return repository.findAll().stream()
                .sorted(Comparator.comparingDouble(Student::getCgpa).reversed())
                .limit(count)
                .collect(Collectors.toList());
    }

    public void updateCgpa(String rollNo, double cgpa) throws StudentNotFoundException {
        findStudent(rollNo).setCgpa(cgpa); // the setter validates the value
    }

    public void deleteStudent(String rollNo) throws StudentNotFoundException {
        if (!repository.delete(rollNo)) {
            throw new StudentNotFoundException(rollNo);
        }
    }

    public double getAverageCgpa() {
        return repository.findAll().stream()
                .mapToDouble(Student::getCgpa)
                .average()
                .orElse(0.0);
    }

    /**
     * POLYMORPHISM in action: one loop over List<Student>, but calculateFee() runs the
     * UndergraduateStudent or PostgraduateStudent version depending on each object.
     */
    public double getTotalFees() {
        double total = 0;
        for (Student s : repository.findAll()) {
            total += s.calculateFee();
        }
        return total;
    }
}
