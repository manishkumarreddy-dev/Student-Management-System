/**
 * OOP concept: INHERITANCE (multilevel) + POLYMORPHISM
 *
 * Person -> Student -> UndergraduateStudent
 *
 * It gives its own answer to calculateFee() and getRole(). When the program calls
 * student.calculateFee() on a Student variable, Java decides at runtime which
 * version to run, based on the real object type.
 */
public class UndergraduateStudent extends Student {

    private static final double BASE_FEE = 150000;
    private static final double MERIT_DISCOUNT = 0.10; // 10% off for CGPA 9 and above

    public UndergraduateStudent(String name, String email, String rollNo, String department, int year, double cgpa) {
        super(name, email, rollNo, department, year, cgpa);
    }

    @Override
    public double calculateFee() {
        return getCgpa() >= 9.0 ? BASE_FEE * (1 - MERIT_DISCOUNT) : BASE_FEE;
    }

    @Override
    protected int maxYear() {
        return 4; // B.Tech is 4 years
    }

    @Override
    public String getRole() {
        return "UG Student";
    }
}
