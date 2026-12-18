/**
 * OOP concept: INHERITANCE + POLYMORPHISM
 *
 * Same parent as UndergraduateStudent, but a different fee rule, a 2-year course
 * and an extra field (research topic). Both types can be stored in one List<Student>
 * and treated the same way, yet each behaves in its own way.
 */
public class PostgraduateStudent extends Student {

    private static final double BASE_FEE = 200000;
    private static final double RESEARCH_GRANT = 25000;

    private String researchTopic;

    public PostgraduateStudent(String name, String email, String rollNo, String department,
                               int year, double cgpa, String researchTopic) {
        super(name, email, rollNo, department, year, cgpa);
        setResearchTopic(researchTopic);
    }

    @Override
    public double calculateFee() {
        // Postgraduates with a research topic receive a fixed grant.
        return researchTopic.isEmpty() ? BASE_FEE : BASE_FEE - RESEARCH_GRANT;
    }

    @Override
    protected int maxYear() {
        return 2; // M.Tech is 2 years
    }

    @Override
    public String getRole() {
        return "PG Student";
    }

    @Override
    public String displayInfo() {
        String topic = researchTopic.isEmpty() ? "" : " | Research: " + researchTopic;
        return super.displayInfo() + topic;
    }

    public String getResearchTopic() {
        return researchTopic;
    }

    public void setResearchTopic(String researchTopic) {
        this.researchTopic = researchTopic == null ? "" : researchTopic.trim();
    }
}
