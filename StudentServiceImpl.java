import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentServiceImpl extends UnicastRemoteObject implements StudentService {

    // MySQL connection details
    private static final String DB_URL =
    "jdbc:mysql://private static final String DB_URL =\r\n" + //
                "\"jdbc:mysql://192.168.1.100:3306/studentdb?useSSL=false&serverTimezone=UTC\";:3306/studentdb?useSSL=false&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Zuruel@005";

    protected StudentServiceImpl() throws RemoteException {
        super();
    }

    @Override
    public List<Student> getAllStudents() throws RemoteException {

        List<Student> students = new ArrayList<>();

        try {
            // Load the MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection conn = DriverManager.getConnection(
                    DB_URL,
                    DB_USER,
                    DB_PASSWORD);

            String query = "SELECT id, name, course, score, email FROM students";

            PreparedStatement stmt = conn.prepareStatement(query);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                students.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getInt("score"),
                        rs.getString("email")
                ));
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace(); // Prints the real error in the terminal
            e.printStackTrace();
            throw new RemoteException("Database error: " + e.getClass().getName() + ": " + e.getMessage(), e);
        }

        return students;
    }
}