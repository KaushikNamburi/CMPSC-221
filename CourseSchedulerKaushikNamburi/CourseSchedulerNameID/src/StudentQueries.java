import java.sql.*;
import java.util.ArrayList;

public class StudentQueries {
    private static Connection connection;
    private static PreparedStatement addStudent;
    private static PreparedStatement getAllStudents;
    private static PreparedStatement getStudent;
    private static ResultSet resultSet;

    public static void addStudent(StudentEntry student) {
        connection = DBConnection.getConnection();
        try {
            addStudent = connection.prepareStatement("INSERT INTO student (studentID, firstName, lastName) VALUES (?, ?, ?)");
            addStudent.setString(1, student.getStudentID());
            addStudent.setString(2, student.getFirstName());
            addStudent.setString(3, student.getLastName());
            addStudent.executeUpdate();
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
    }
    
    public static void dropStudent(String studentID) {
    try {
        Connection connection = DBConnection.getConnection();
        PreparedStatement p = connection.prepareStatement(
                "DELETE FROM Schedule WHERE StudentID = ?"
        );
        p.setString(1, studentID);
        p.executeUpdate();
        PreparedStatement ps = connection.prepareStatement(
            "DELETE FROM Student WHERE StudentID = ? "
        );
        ps.setString(1, studentID);
        ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}


    public static ArrayList<StudentEntry> getAllStudents() {
        connection = DBConnection.getConnection();
        ArrayList<StudentEntry> students = new ArrayList<>();
        try {
            getAllStudents = connection.prepareStatement("SELECT * FROM student ORDER BY studentID");
            resultSet = getAllStudents.executeQuery();
            while (resultSet.next()) {
                students.add(new StudentEntry(
                    resultSet.getString("studentID"),
                    resultSet.getString("firstName"),
                    resultSet.getString("lastName")
                ));
            }
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return students;
    }

    public static StudentEntry getStudent(String studentID) {
        connection = DBConnection.getConnection();
        StudentEntry student = null;
        try {
            getStudent = connection.prepareStatement("SELECT * FROM student WHERE studentID = ?");
            getStudent.setString(1, studentID);
            resultSet = getStudent.executeQuery();
            if (resultSet.next()) {
                student = new StudentEntry(
                    resultSet.getString("studentID"),
                    resultSet.getString("firstName"),
                    resultSet.getString("lastName")
                );
            }
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return student;
    }
}
