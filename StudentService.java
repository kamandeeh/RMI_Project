import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/*
 * Name: [Your Name]
 * Student Number: [Your Admission Number]
 * Date: 06/07/2026
 *
 * Question 4: Remote interface. The client calls getAllStudents() to
 * retrieve every row of the MySQL student_data table (hosted on the server).
 */
public interface StudentService extends Remote {
    List<Student> getAllStudents() throws RemoteException;
}
