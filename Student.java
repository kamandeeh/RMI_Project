import java.io.Serializable;

/*
 * Name: [Your Name]
 * Student Number: [Your Admission Number]
 * Date: 06/07/2026
 *
 * Question 4: Simple data-holder class representing one row of the
 * student_data table. It MUST implement Serializable, because RMI
 * serializes return values (and parameters) to send them over the
 * network from the server's JVM to the client's JVM.
 */
public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int id;
    private final String name;
    private final String course;
    private final int score;
    private final String email;

    public Student(int id, String name, String course, int score, String email) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.score = score;
        this.email = email;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public int getScore() { return score; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + course + " | " + score + " | " + email;
    }
}
