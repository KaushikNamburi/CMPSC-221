/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author kaush
 */
public class ClassEntry {
    private String semester;
    private final String courseCode;
    private static int seats;
    public ClassEntry(String sem, String code, int numofseats){
        this.semester = sem;
        this.courseCode = code;
        this.seats = numofseats;
    }
    public String getSemester(){
        return semester;
    }
    public String getCourseCode(){
        return courseCode;
    }
    public int getSeats(){
        return seats;
    }
    
}
