import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MultiTableQueries {
    private static Connection connection;
    private static PreparedStatement getAllClassDescriptions;
    private static ResultSet resultSet;
    public static ArrayList<StudentEntry> getScheduledStudentsByClass(String semester, String courseCode) {
    ArrayList<StudentEntry> scheduledStudents = new ArrayList<>();
    
    try {
        Connection connection = DBConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement(
            "SELECT StudentID FROM Schedule WHERE Semester = ? AND CourseCode = ? AND Status = 'S' ORDER BY Timestamp"
        );
        ps.setString(1, semester);
        ps.setString(2, courseCode);
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            String studentID = rs.getString("StudentID");
            StudentEntry student = StudentQueries.getStudent(studentID); // Assumes this method is implemented
            if (student != null) {
                scheduledStudents.add(student);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    
    return scheduledStudents;
}

public static ArrayList<StudentEntry> getWaitlistedStudentsByClass(String semester, String courseCode) {
    ArrayList<StudentEntry> waitlistedStudents = new ArrayList<>();
    
    try {
        Connection connection = DBConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement(
            "SELECT StudentID FROM Schedule WHERE Semester = ? AND CourseCode = ? AND Status = 'W' ORDER BY Timestamp"
        );
        ps.setString(1, semester);
        ps.setString(2, courseCode);
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            String studentID = rs.getString("StudentID");
            StudentEntry student = StudentQueries.getStudent(studentID); // Reuse from existing class
            if (student != null) {
                waitlistedStudents.add(student);
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    
    return waitlistedStudents;
}

    public static ArrayList<ClassDescription> getAllClassDescriptions(String semester) {
        connection = DBConnection.getConnection();
        ArrayList<ClassDescription> descriptions = new ArrayList<>();
        try {
            getAllClassDescriptions = connection.prepareStatement(
                "SELECT Class.CourseCode, Course.Description, Class.Seats " +
                "FROM Class JOIN Course ON Class.CourseCode = Course.CourseCode " +
                "WHERE Class.Semester = ? ORDER BY Class.CourseCode"
            );
            getAllClassDescriptions.setString(1, semester);
            resultSet = getAllClassDescriptions.executeQuery();
            while (resultSet.next()) {
                descriptions.add(new ClassDescription(resultSet.getString(1), resultSet.getString(2), resultSet.getInt(3)));
            }
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return descriptions;
    }
    
    public static ArrayList<StudentEntry> getAllStudentsInCourse(String semester, String courseCode, String status) {
    ArrayList<StudentEntry> students = new ArrayList<>();
    try {
        Connection connection = DBConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement(
                "SELECT * FROM STUDENT WHERE STUDENTID IN (SELECT STUDENTID FROM Schedule WHERE Semester = ? AND CourseCode = ? and Status = ?)"
        );
        ps.setString(1, semester);
        ps.setString(2, courseCode);
        ps.setString(3, status);

        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            students.add(new StudentEntry(
                rs.getString("StudentID"),
                rs.getString("FirstName"),
                rs.getString("LastName")
            ));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return students;
}

}