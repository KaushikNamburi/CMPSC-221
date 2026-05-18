/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author kaush
 */
public class CourseEntry {
    private String courseCode;
    private String description;
    public CourseEntry(String code, String desc){
        this.courseCode = code;
        this.description = desc;
    }
    public String getCourseCode(){
        return courseCode;
    }
    public String getDescription(){
        return description;
    }
}
