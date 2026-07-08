import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

/*
 * Name: [Your Name]
 * Student Number: [Your Admission Number]
 * Date: 06/07/2026
 *
 * Question 4: Starts the registry and binds the StudentService so the
 * JavaFX client can look it up and retrieve the student list.
 */
public class Server {
    public static void main(String[] args) {
        try {
            StudentService studentService = new StudentServiceImpl();

            Registry registry = LocateRegistry.getRegistry("10.55.20.143", 1099);
            registry.rebind("StudentService", studentService);

            System.out.println("Student server is ready on port 1099.");
        } catch (Exception e) {
            System.err.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
