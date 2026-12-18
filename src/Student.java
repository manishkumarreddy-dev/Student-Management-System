/**
 * OOP concept: INHERITANCE
 *
 * Student "is a" Person, so it extends Person and gets name, email and their
 * getters/setters for free. It adds its own student-specific fields.
 *
 * Student is still abstract, because the fee depends on the kind of student.
 * calculateFee() is left for UndergraduateStudent and PostgraduateStudent to define.
 */
public abstract class Student extends Person {

    private final String rollNo;   // never changes after creation, so it is final
    private String department;
    private int year;
    private double cgpa;

    protected Student(String name, String email, String rollNo, String department, int year, double cgpa) {
        super(name, email); // calls the Person constructor
        if (rollNo == null || !rollNo.matches("[A-Za-z0-9-]{3,20}")) {
            throw new IllegalArgumentException("Roll number must be 3-20 letters, digits or hyphens.");
        }
        this.rollNo = rollNo.toUpperCase();
        setDepartment(department);
        setYear(year);
        setCgpa(cgpa);
    }

    // Each kind of student must provide its own fee calculation.
    public abstract double calculateFee();

    // Maximum year allowed for this kind of student (overridden by subclasses).
    protected abstract int maxYear();

    @Override
    public String getRole() {
        return "Student";
    }

    /**
     * OOP concept: METHOD OVERRIDING (runtime polymorphism)
     * Person already has displayInfo(). Student replaces it with a more detailed version,
     * but still reuses the parent's version through super.displayInfo().
     */
    @Override
    public String displayInfo() {
        return String.format("%-10s | %s | Dept: %-5s | Year: %d | CGPA: %.2f | Fee: Rs %,.0f",
                rollNo, super.displayInfo(), department, year, cgpa, calculateFee());
    }

    public String getRollNo() {
        return rollNo;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department cannot be empty.");
        }
        this.department = department.trim().toUpperCase();
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year < 1 || year > maxYear()) {
            throw new IllegalArgumentException("Year must be between 1 and " + maxYear() + ".");
        }
        this.year = year;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        if (cgpa < 0 || cgpa > 10) {
            throw new IllegalArgumentException("CGPA must be between 0 and 10.");
        }
        this.cgpa = cgpa;
    }
}
