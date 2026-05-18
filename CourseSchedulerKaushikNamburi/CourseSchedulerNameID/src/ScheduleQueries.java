import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;

public class ScheduleQueries {
    private static Connection connection;
    private static PreparedStatement addScheduleEntry;
    private static PreparedStatement getScheduledStudent;
    private static PreparedStatement getScheduledStudentCount;
    private static PreparedStatement getWaitlistedStudentsByClass;
    private static ResultSet resultSet;

    public static boolean addScheduleEntry(ScheduleEntry entry) {
        connection = DBConnection.getConnection();
        boolean success = false;
        try {
            addScheduleEntry = connection.prepareStatement(
                "INSERT INTO schedule (semester, courseCode, studentID, status, timestamp) VALUES (?, ?, ?, ?, ?)"
            );
            addScheduleEntry.setString(1, entry.getSemester());
            addScheduleEntry.setString(2, entry.getCourseCode());
            addScheduleEntry.setString(3, entry.getStudentID());
            addScheduleEntry.setString(4, entry.getStatus());
            addScheduleEntry.setTimestamp(5, entry.getTimestamp());
            addScheduleEntry.executeUpdate();
            success = true;
        }  catch (SQLException sqlException) {
            sqlException.printStackTrace();
        } 
        return success;
    }
    public static void dropScheduledClass(String courseCode, String studentID){
        try{
            Connection connection = DBConnection.getConnection();
            PreparedStatement ps = connection.prepareStatement(
                    "DELETE FROM Schedule WHERE CourseCode = ? AND StudentID = ?"
            );
            ps.setString(1, courseCode);
            ps.setString(2, studentID);
            ps.executeUpdate();
        } catch (SQLException e) {
        e.printStackTrace();
    }
        
    }
    public static void dropScheduleByCourse( String courseCode) {
    try {
        Connection connection = DBConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement(
            "DELETE FROM Schedule WHERE CourseCode = ?"
        );
        ps.setString(1, courseCode);
        ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}
    
    public static ArrayList<ScheduleEntry> getWaitlistedStudentsByClass(String semester, String courseCode) {
    ArrayList<ScheduleEntry> waitlist = new ArrayList<>();
    try {
        Connection connection = DBConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement(
            "SELECT * FROM Schedule WHERE Semester = ? AND CourseCode = ? AND Status = 'W' ORDER BY Timestamp"
        );
        ps.setString(1, semester);
        ps.setString(2, courseCode);
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            waitlist.add(new ScheduleEntry(
                rs.getString("Semester"),
                rs.getString("CourseCode"),
                rs.getString("StudentID"),
                rs.getString("Status"),
                rs.getTimestamp("Timestamp")
            ));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return waitlist;
}

    public static void updateScheduleEntry(ScheduleEntry entry) {
    try {
        Connection connection = DBConnection.getConnection();
        PreparedStatement ps = connection.prepareStatement(
            "UPDATE Schedule SET Status = ?, Timestamp = ? WHERE Semester = ? AND CourseCode = ? AND StudentID = ?"
        );
        ps.setString(1, entry.getStatus());
        ps.setTimestamp(2, entry.getTimestamp());
        ps.setString(3, entry.getSemester());
        ps.setString(4, entry.getCourseCode());
        ps.setString(5, entry.getStudentID());
        ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}


    public static ArrayList<ScheduleEntry> getScheduledStudent(String semester, String studentID) {
        connection = DBConnection.getConnection();
        ArrayList<ScheduleEntry> entries = new ArrayList<>();
        try {
            getScheduledStudent = connection.prepareStatement("SELECT Semester, CourseCode, StudentID, Status, Timestamp FROM Schedule WHERE Semester = ? AND StudentID = ? ORDER BY Timestamp");
            getScheduledStudent.setString(1, semester);
            getScheduledStudent.setString(2, studentID);
            resultSet = getScheduledStudent.executeQuery();
            while (resultSet.next()) {
                entries.add(new ScheduleEntry(resultSet.getString(1), resultSet.getString(2), resultSet.getString(3), resultSet.getString(4), resultSet.getTimestamp(5)));
            }
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return entries;
    }

    public static int getScheduledStudentCount(String semester, String courseCode) {
        connection = DBConnection.getConnection();
        int count = 0;
        try {
            getScheduledStudentCount = connection.prepareStatement(
                "SELECT COUNT(*) FROM schedule WHERE semester = ? AND courseCode = ? AND status = 'S'"
            );
            getScheduledStudentCount.setString(1, semester);
            getScheduledStudentCount.setString(2, courseCode);
            resultSet = getScheduledStudentCount.executeQuery();

            if (resultSet.next()) {
                count = resultSet.getInt(1);
            }
        } catch (SQLException sqlException) {
            sqlException.printStackTrace();
        }
        return count;
    }

    
}
