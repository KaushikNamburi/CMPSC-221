
import java.awt.Dimension;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Calendar;
import javax.swing.BoxLayout;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author acv
 */
public class MainFrame extends javax.swing.JFrame {

    /**
     * Creates new form MainFrame
     */
    private String currentSemester;
    private String author;
    private String projectDate;
    
    private javax.swing.JComboBox<String> addCourseComboBox, dropClassStudentComboBox,dropClassCourseComboBox2;
            ;
    private javax.swing.JTextField addCourseCodeField;
    private javax.swing.JTextArea addCourseDescriptionField;
    private javax.swing.JScrollPane addCourseDescriptionScrollPane, displayClassListScheduledScrollPane, displayClassListWaitlistedScrollPane; 
    private javax.swing.JButton addCourseSubmitButton, dropClassSubmitButton2;
    private javax.swing.JLabel addCourseStatusLabel, dropClassStatusLabel2;
    
    private javax.swing.JComboBox<String> addClassSemesterComboBox, addClassCourseComboBox, dropClassCourseComboBox, dropStudentComboBox, displayClassListCourseComboBox, displayClassListSemesterComboBox;
    private javax.swing.JTextField addClassSeatsField;
    private javax.swing.JButton addClassSubmitButton, dropClassSubmitButton;
    private javax.swing.JLabel addClassStatusLabel, dropClassStatusLabel, dropStudentStatusLabel;
    
    private javax.swing.JTextField addStudentIDField, addStudentFirstNameField, addStudentLastNameField;
    private javax.swing.JButton addStudentSubmitButton, dropStudentSubmitButton, displayClassListSubmitButton;
    private javax.swing.JLabel addStudentStatusLabel;
    
    private javax.swing.JTabbedPane studentTabbedPane;
    private javax.swing.JPanel scheduleClassPanel, displaySchedulePanel, displayClassesPanel, dropClassPanel;
    private javax.swing.JComboBox<String> scheduleClassSemesterComboBox, scheduleClassStudentComboBox, scheduleClassCourseComboBox;
    private javax.swing.JButton scheduleClassSubmitButton;
    private javax.swing.JLabel scheduleClassStatusLabel;
    private javax.swing.JComboBox<String> displayScheduleSemesterComboBox, displayScheduleStudentComboBox;
    private javax.swing.JButton displayScheduleButton;
    private javax.swing.JTable displayScheduleTable, displayClassListScheduledTable, displayClassListWaitlistedTable;
    private javax.swing.JScrollPane displayScheduleScrollPane;
    private javax.swing.JComboBox<String> displayClassesSemesterComboBox;
    private javax.swing.JButton displayClassesButton;
    private javax.swing.JTable displayClassesTable;
    private javax.swing.JScrollPane displayClassesScrollPane;

    public MainFrame() {
        initComponents();
        checkData();
        
        initializeAddCoursePanel();
        initializeAddClassPanel();
        initializeAddStudentPanel();
        initializeStudentPanel();
        initializeDropClassPanel();
        initializeDropStudentPanel();
        initializeDisplayClassList();
        
        
        rebuildSemesterComboBoxes();
        rebuildCourseComboBoxes();
        rebuildClassComboBoxes();
        rebuildStudentComboBoxes();
        
        changeSemesterButton.addActionListener(e -> {
        currentSemester = (String) currentSemesterComboBox.getSelectedItem();
        currentSemesterLabel.setText(currentSemester);
        rebuildClassComboBoxes();
    });
   }

    public void rebuildSemesterComboBoxes() {
        ArrayList<String> semesters = SemesterQueries.getSemesterList();
        currentSemesterComboBox.setModel(new javax.swing.DefaultComboBoxModel(semesters.toArray()));
        // Check for null to prevent NullPointerException
        if (addClassSemesterComboBox != null) {
            addClassSemesterComboBox.setModel(new javax.swing.DefaultComboBoxModel(semesters.toArray()));
        }
        if (scheduleClassSemesterComboBox != null) {
            scheduleClassSemesterComboBox.setModel(new javax.swing.DefaultComboBoxModel(semesters.toArray()));
        }
        if (displayScheduleSemesterComboBox != null) {
            displayScheduleSemesterComboBox.setModel(new javax.swing.DefaultComboBoxModel(semesters.toArray()));
        }
        if (displayClassesSemesterComboBox != null) {
            displayClassesSemesterComboBox.setModel(new javax.swing.DefaultComboBoxModel(semesters.toArray()));
        }
        
        if (semesters.size() > 0) {
            currentSemesterLabel.setText(semesters.get(0));
            currentSemester = semesters.get(0);
        } else {
            currentSemesterLabel.setText("None, add a semester.");
            currentSemester = "None";
        }
    }
    
    private void initializeAddCoursePanel() {
        jPanel4.setLayout(new java.awt.FlowLayout());
        addCourseCodeField = new javax.swing.JTextField(10);
        addCourseDescriptionField = new javax.swing.JTextArea(4,30);
        addCourseDescriptionField.setLineWrap(true); // Enable line wrapping
        addCourseDescriptionField.setWrapStyleWord(true); // Wrap at word boundaries
        addCourseDescriptionScrollPane = new javax.swing.JScrollPane(addCourseDescriptionField);
        addCourseSubmitButton = new javax.swing.JButton("Submit");
        addCourseStatusLabel = new javax.swing.JLabel(" ");
        jPanel4.add(new javax.swing.JLabel("Course Code:"));
        jPanel4.add(addCourseCodeField);
        jPanel4.add(new javax.swing.JLabel("Description:"));
        jPanel4.add(addCourseDescriptionField);
        jPanel4.add(addCourseSubmitButton);
        jPanel4.add(addCourseStatusLabel);
        addCourseSubmitButton.addActionListener(e -> {
            String code = addCourseCodeField.getText().trim();
            String desc = addCourseDescriptionField.getText().trim().replaceAll("\\s+", " ");
            if (!code.isEmpty() && !desc.isEmpty()) {
                CourseQueries.addCourse(new CourseEntry(code, desc));
                addCourseStatusLabel.setText("Course " + code + " added.");
                rebuildCourseComboBoxes();
                rebuildClassComboBoxes();
            } else {
                addCourseStatusLabel.setText("Please enter course code and description.");
            }
        });
    }
    
    private void initializeAddClassPanel() {
        jPanel6.setLayout(new java.awt.FlowLayout());
        addClassSemesterComboBox = new javax.swing.JComboBox<>();
        addClassCourseComboBox = new javax.swing.JComboBox<>();
        addClassSeatsField = new javax.swing.JTextField(5);
        addClassSubmitButton = new javax.swing.JButton("Submit");
        addClassStatusLabel = new javax.swing.JLabel(" ");
        jPanel6.add(new javax.swing.JLabel("Semester:"));
        jPanel6.add(addClassSemesterComboBox);
        jPanel6.add(new javax.swing.JLabel("Course Code:"));
        jPanel6.add(addClassCourseComboBox);
        jPanel6.add(new javax.swing.JLabel("Seats:"));
        jPanel6.add(addClassSeatsField);
        jPanel6.add(addClassSubmitButton);
        jPanel6.add(addClassStatusLabel);
        addClassSubmitButton.addActionListener(e -> {
            String semester = (String) addClassSemesterComboBox.getSelectedItem();
            String courseCode = (String) addClassCourseComboBox.getSelectedItem();
            String seatsText = addClassSeatsField.getText().trim();
            try {
                int seats = Integer.parseInt(seatsText);
                if (semester != null && courseCode != null && seats > 0) {
                    ClassQueries.addClass(new ClassEntry(semester, courseCode, seats));
                    addClassStatusLabel.setText("Class " + courseCode + " for " + semester + " added.");
                    rebuildClassComboBoxes();
                } else {
                    addClassStatusLabel.setText("Invalid input.");
                }
            } catch (NumberFormatException ex) {
                addClassStatusLabel.setText("Seats must be a positive integer.");
            }
        });
    }
    
    private void initializeDisplayClassList(){
        jPanel5.setLayout(new BoxLayout(jPanel5, BoxLayout.Y_AXIS));
        //jPanel5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 50, 10));
        displayClassListCourseComboBox = new javax.swing.JComboBox<>();
        displayClassListCourseComboBox.setMaximumSize(new Dimension(200, 30));
        displayClassListSemesterComboBox = new javax.swing.JComboBox<>();
        displayClassListSubmitButton = new javax.swing.JButton("Submit");
        displayClassListScheduledTable = new javax.swing.JTable();
        displayClassListScheduledScrollPane = new javax.swing.JScrollPane(displayClassListScheduledTable);
        displayClassListScheduledScrollPane.setMaximumSize(new Dimension(400, 100));
        displayClassListWaitlistedTable = new javax.swing.JTable();
        displayClassListWaitlistedScrollPane = new javax.swing.JScrollPane(displayClassListWaitlistedTable);
        displayClassListWaitlistedScrollPane.setMaximumSize(new Dimension(400, 100));
        jPanel5.add(new javax.swing.JLabel("Course Code:"));
        jPanel5.add(displayClassListCourseComboBox);
        jPanel5.add(displayClassListSubmitButton);
        jPanel5.add(new javax.swing.JLabel("Scheduled Students in the Class"));
        jPanel5.add(displayClassListScheduledScrollPane);
        jPanel5.add(new javax.swing.JLabel("Waitlisted Students in the Class in Waitlist Order"));
        jPanel5.add(displayClassListWaitlistedScrollPane);
        jTabbedPane2.addTab("Display Class List", jPanel5);
        displayClassListSubmitButton.addActionListener(e -> {
            String thisSemester = (String) currentSemesterComboBox.getSelectedItem();
            String courseCode = (String) displayClassListCourseComboBox.getSelectedItem();
            if (thisSemester != null && courseCode != null) {
                ArrayList<StudentEntry> students = MultiTableQueries.getAllStudentsInCourse(thisSemester, courseCode, "S");
                DefaultTableModel model = new DefaultTableModel(new Object[]{"First Name", "Last Name", "StudentID"}, 0);
                for(StudentEntry student: students){
                    model.addRow(new Object[]{student.getFirstName(),student.getLastName(),student.getStudentID()});
                }
                displayClassListScheduledTable.setModel(model);
                students = MultiTableQueries.getAllStudentsInCourse(thisSemester, courseCode, "W");
                model = new DefaultTableModel(new Object[]{"First Name", "Last Name", "StudentID"}, 0);
                for(StudentEntry student: students){
                    model.addRow(new Object[]{student.getFirstName(),student.getLastName(),student.getStudentID()});
                }
                displayClassListWaitlistedTable.setModel(model);
            }
        });
    }
    
    private void initializeDropClassPanel() {
        
        //jPanel9 = new javax.swing.JPanel();
        jPanel9.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 50, 10));
        dropClassCourseComboBox = new javax.swing.JComboBox<>();
        dropClassSubmitButton = new javax.swing.JButton("Submit");
        dropClassStatusLabel = new javax.swing.JLabel(" ");
        jPanel9.add(new javax.swing.JLabel("Course Code:"));
        jPanel9.add(dropClassCourseComboBox);
        jPanel9.add(dropClassSubmitButton);
        jPanel9.add(dropClassStatusLabel);
        jTabbedPane2.addTab("Drop Class", jPanel9);
        dropClassSubmitButton.addActionListener(e -> {
            String courseCode = (String) dropClassCourseComboBox.getSelectedItem();
            ScheduleQueries.dropScheduleByCourse(courseCode);
            rebuildClassComboBoxes();
        });
    }
    
    private void initializeDropStudentPanel() {
        
        jPanel8.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 50, 10));
        dropStudentComboBox = new javax.swing.JComboBox<>();
        dropStudentSubmitButton = new javax.swing.JButton("Submit");
        dropStudentStatusLabel = new javax.swing.JLabel(" ");
        jPanel8.add(new javax.swing.JLabel("Student ID:"));
        jPanel8.add(dropStudentComboBox);
        jPanel8.add(dropStudentSubmitButton);
        jPanel8.add(dropStudentStatusLabel);
        jTabbedPane2.addTab("Drop Student", jPanel8);
        dropStudentSubmitButton.addActionListener(e -> {
            String studentID = (String) dropStudentComboBox.getSelectedItem();
            StudentQueries.dropStudent(studentID);
            rebuildStudentComboBoxes();
        });
    }
    
    private void initializeAddStudentPanel() {
        jPanel7.setLayout(new java.awt.FlowLayout());
        addStudentIDField = new javax.swing.JTextField(10);
        addStudentFirstNameField = new javax.swing.JTextField(10);
        addStudentLastNameField = new javax.swing.JTextField(10);
        addStudentSubmitButton = new javax.swing.JButton("Submit");
        addStudentStatusLabel = new javax.swing.JLabel(" ");
        jPanel7.add(new javax.swing.JLabel("Student ID:"));
        jPanel7.add(addStudentIDField);
        jPanel7.add(new javax.swing.JLabel("First Name:"));
        jPanel7.add(addStudentFirstNameField);
        jPanel7.add(new javax.swing.JLabel("Last Name:"));
        jPanel7.add(addStudentLastNameField);
        jPanel7.add(addStudentSubmitButton);
        jPanel7.add(addStudentStatusLabel);
        addStudentSubmitButton.addActionListener(e -> {
            String id = addStudentIDField.getText().trim();
            String firstName = addStudentFirstNameField.getText().trim();
            String lastName = addStudentLastNameField.getText().trim();
            if (!id.isEmpty() && !firstName.isEmpty() && !lastName.isEmpty()) {
                StudentQueries.addStudent(new StudentEntry(id, firstName, lastName));
                addStudentStatusLabel.setText(lastName + ", " + firstName + " added.");
                rebuildStudentComboBoxes();
            } else {
                addStudentStatusLabel.setText("Please enter all student details.");
            }
        });
    }
    
    private void initializeStudentPanel() {
        studentTabbedPane = new javax.swing.JTabbedPane();
        scheduleClassPanel = new javax.swing.JPanel();
        displaySchedulePanel = new javax.swing.JPanel();
        displayClassesPanel = new javax.swing.JPanel();
        dropClassPanel = new javax.swing.JPanel();
        jPanel2.setLayout(new java.awt.BorderLayout());
        jPanel2.add(studentTabbedPane, java.awt.BorderLayout.CENTER);

        // Schedule Class Tab
        scheduleClassPanel.setLayout(new java.awt.FlowLayout());
        scheduleClassSemesterComboBox = new javax.swing.JComboBox<>();
        scheduleClassStudentComboBox = new javax.swing.JComboBox<>();
        scheduleClassCourseComboBox = new javax.swing.JComboBox<>();
        scheduleClassSubmitButton = new javax.swing.JButton("Schedule");
        scheduleClassStatusLabel = new javax.swing.JLabel(" ");
        scheduleClassPanel.add(new javax.swing.JLabel("Student:"));
        scheduleClassPanel.add(scheduleClassStudentComboBox);
        scheduleClassPanel.add(new javax.swing.JLabel("Course:"));
        scheduleClassPanel.add(scheduleClassCourseComboBox);
        scheduleClassPanel.add(scheduleClassSubmitButton);
        scheduleClassPanel.add(scheduleClassStatusLabel);
        scheduleClassSubmitButton.addActionListener(e -> {
            String semester = (String) currentSemesterComboBox.getSelectedItem();
            String studentID = (String) scheduleClassStudentComboBox.getSelectedItem();
            String courseCode = (String) scheduleClassCourseComboBox.getSelectedItem();
            if (semester != null && studentID != null && courseCode != null) {
                int seats = ClassQueries.getClassSeats(semester, courseCode);
                int scheduledCount = ScheduleQueries.getScheduledStudentCount(semester, courseCode);
                String status;
                if (scheduledCount < seats) {
                    status = "S";
                } else {
                    status = "W";
                }
                boolean success = ScheduleQueries.addScheduleEntry(new ScheduleEntry(semester, courseCode, studentID, status, new Timestamp(System.currentTimeMillis())));
                String statusText;
                if(success == false){
                    statusText = "already registered";
                }
                else{
                    if (status.equals("S")) {
                        statusText = "scheduled";
                    } else {
                        statusText = "waitlisted";
                    } 
                }
                
                scheduleClassStatusLabel.setText("Class " + courseCode + " " + statusText + " for student.");
            } else {
                scheduleClassStatusLabel.setText("Please select all fields.");
            }
        });
        studentTabbedPane.addTab("Schedule Class", scheduleClassPanel);

        // Display Schedule Tab
        displaySchedulePanel.setLayout(new java.awt.BorderLayout());
        JPanel displayScheduleInputPanel = new JPanel(new java.awt.FlowLayout());
        displayScheduleSemesterComboBox = new javax.swing.JComboBox<>();
        displayScheduleStudentComboBox = new javax.swing.JComboBox<>();
        displayScheduleButton = new javax.swing.JButton("Display");
        displayScheduleInputPanel.add(new javax.swing.JLabel("Semester:"));
        displayScheduleInputPanel.add(displayScheduleSemesterComboBox);
        displayScheduleInputPanel.add(new javax.swing.JLabel("Student:"));
        displayScheduleInputPanel.add(displayScheduleStudentComboBox);
        displayScheduleInputPanel.add(displayScheduleButton);
        displayScheduleTable = new javax.swing.JTable();
        displayScheduleScrollPane = new javax.swing.JScrollPane(displayScheduleTable);
        displaySchedulePanel.add(displayScheduleInputPanel, java.awt.BorderLayout.NORTH);
        displaySchedulePanel.add(displayScheduleScrollPane, java.awt.BorderLayout.CENTER);
        displayScheduleButton.addActionListener(e -> {
            String semester = (String) displayScheduleSemesterComboBox.getSelectedItem();
            String studentID = (String) displayScheduleStudentComboBox.getSelectedItem();
            if (semester != null && studentID != null) {
                ArrayList<ScheduleEntry> schedule = ScheduleQueries.getScheduledStudent(semester, studentID);
                DefaultTableModel model = new DefaultTableModel(new Object[]{"Course Code", "Status"}, 0);
                for (ScheduleEntry entry : schedule) {
                    String displayStatus;
                    if (entry.getStatus().equals("S")) {
                        displayStatus = "Scheduled";
                    } else {
                        displayStatus = "Waitlisted";
                    }
                    model.addRow(new Object[]{entry.getCourseCode(), displayStatus});
                }
                displayScheduleTable.setModel(model);
            }
        });
        studentTabbedPane.addTab("Display Schedule", displaySchedulePanel);

        // Display Classes Tab
        displayClassesPanel.setLayout(new java.awt.BorderLayout());
        JPanel displayClassesInputPanel = new JPanel(new java.awt.FlowLayout());
        displayClassesSemesterComboBox = new javax.swing.JComboBox<>();
        displayClassesButton = new javax.swing.JButton("Display");
        displayClassesInputPanel.add(new javax.swing.JLabel("Semester:"));
        displayClassesInputPanel.add(displayClassesSemesterComboBox);
        displayClassesInputPanel.add(displayClassesButton);
        displayClassesTable = new javax.swing.JTable();
        displayClassesScrollPane = new javax.swing.JScrollPane(displayClassesTable);
        displayClassesPanel.add(displayClassesInputPanel, java.awt.BorderLayout.NORTH);
        displayClassesPanel.add(displayClassesScrollPane, java.awt.BorderLayout.CENTER);
        displayClassesButton.addActionListener(e -> {
            String semester = (String) displayClassesSemesterComboBox.getSelectedItem();
            if (semester != null) {
                ArrayList<ClassDescription> classes = MultiTableQueries.getAllClassDescriptions(semester);
                DefaultTableModel model = new DefaultTableModel(new Object[]{"Course Code", "Description", "Seats"}, 0);
                for (ClassDescription desc : classes) {
                    model.addRow(new Object[]{desc.getCourseCode(), desc.getDescription(), desc.getSeats()});
                }
                displayClassesTable.setModel(model);
            }
        });
        studentTabbedPane.addTab("Display Classes", displayClassesPanel);
        
        //Drop Class Panel
        dropClassPanel.setLayout(new java.awt.FlowLayout());
        dropClassStudentComboBox = new javax.swing.JComboBox<>();
        dropClassCourseComboBox2 = new javax.swing.JComboBox<>();
        dropClassSubmitButton2 = new javax.swing.JButton("Drop");
        dropClassStatusLabel2 = new javax.swing.JLabel(" ");
        dropClassPanel.add(new javax.swing.JLabel("Student:"));
        dropClassPanel.add(dropClassStudentComboBox);
        dropClassPanel.add(new javax.swing.JLabel("Course:"));
        dropClassPanel.add(dropClassCourseComboBox2);
        dropClassPanel.add(dropClassSubmitButton2);
        dropClassPanel.add(dropClassStatusLabel2);
        dropClassSubmitButton2.addActionListener(e -> {
        String courseCode = (String) dropClassCourseComboBox2.getSelectedItem();
        String studentID = (String) dropClassStudentComboBox.getSelectedItem();
        ScheduleQueries.dropScheduledClass(courseCode, studentID); // Make student version
        dropClassStatusLabel2.setText("Class Dropped");
        rebuildClassComboBoxes();
    });
        studentTabbedPane.addTab("Drop Class", dropClassPanel);
    }
    
    public void rebuildCourseComboBoxes() {
        ArrayList<String> courses = CourseQueries.getAllCourseCodes();
        addClassCourseComboBox.setModel(new javax.swing.DefaultComboBoxModel(courses.toArray()));
        dropClassCourseComboBox.setModel(new javax.swing.DefaultComboBoxModel(courses.toArray()));
        displayClassListCourseComboBox.setModel(new javax.swing.DefaultComboBoxModel(courses.toArray()));
        scheduleClassCourseComboBox.setModel(new javax.swing.DefaultComboBoxModel(courses.toArray()));
        dropClassCourseComboBox2.setModel(new javax.swing.DefaultComboBoxModel(courses.toArray()));
    }

    public void rebuildClassComboBoxes() {
        ArrayList<String> classes = ClassQueries.getAllCourseCodes(currentSemester);
        scheduleClassCourseComboBox.setModel(new javax.swing.DefaultComboBoxModel(classes.toArray()));
    }

    public void rebuildStudentComboBoxes() {
        ArrayList<StudentEntry> students = StudentQueries.getAllStudents();
        ArrayList<String> studentNames = new ArrayList<>();
        for (StudentEntry student : students) {
            studentNames.add(student.getStudentID());
        }
        scheduleClassStudentComboBox.setModel(new javax.swing.DefaultComboBoxModel(studentNames.toArray()));
        dropStudentComboBox.setModel(new javax.swing.DefaultComboBoxModel(studentNames.toArray()));
        displayScheduleStudentComboBox.setModel(new javax.swing.DefaultComboBoxModel(studentNames.toArray()));
        dropClassStudentComboBox.setModel(new javax.swing.DefaultComboBoxModel(studentNames.toArray()));
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        addSemesterTextfield = new javax.swing.JTextField();
        addSemesterSubmitButton = new javax.swing.JButton();
        addSemesterStatusLabel = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        currentSemesterLabel = new javax.swing.JLabel();
        currentSemesterComboBox = new javax.swing.JComboBox<>();
        changeSemesterButton = new javax.swing.JButton();
        aboutButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Comic Sans MS", 1, 30)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 153, 153));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Course Scheduler");

        jLabel3.setText("Semester Name:");

        addSemesterTextfield.setColumns(20);
        addSemesterTextfield.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addSemesterTextfieldActionPerformed(evt);
            }
        });

        addSemesterSubmitButton.setText("Submit");
        addSemesterSubmitButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addSemesterSubmitButtonActionPerformed(evt);
            }
        });

        addSemesterStatusLabel.setText("                                                   ");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(addSemesterTextfield, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(87, 87, 87)
                        .addComponent(addSemesterSubmitButton))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(addSemesterStatusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(addSemesterTextfield, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(addSemesterSubmitButton)
                .addGap(18, 18, 18)
                .addComponent(addSemesterStatusLabel)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane2.addTab("Add Semester", jPanel3);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jTabbedPane2.addTab("Add Course", jPanel4);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jTabbedPane2.addTab("Add Class", jPanel6);

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jTabbedPane2.addTab("Add Student", jPanel7);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jTabbedPane2.addTab("Display Class List", jPanel5);

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jTabbedPane2.addTab("Drop Student", jPanel8);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jTabbedPane2.addTab("Drop Class", jPanel9);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane2)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addComponent(jTabbedPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Admin", jPanel1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Student", jPanel2);

        jLabel2.setFont(new java.awt.Font("Comic Sans MS", 1, 16)); // NOI18N
        jLabel2.setText("Current Semester: ");

        currentSemesterLabel.setFont(new java.awt.Font("Comic Sans MS", 0, 16)); // NOI18N
        currentSemesterLabel.setText("           ");

        currentSemesterComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        currentSemesterComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                currentSemesterComboBoxActionPerformed(evt);
            }
        });

        changeSemesterButton.setText("Change Semester");

        aboutButton.setText("About");
        aboutButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                aboutButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTabbedPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(currentSemesterLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(currentSemesterComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(changeSemesterButton)
                                .addGap(31, 31, 31)
                                .addComponent(aboutButton)))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(currentSemesterLabel)
                    .addComponent(currentSemesterComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(changeSemesterButton)
                    .addComponent(aboutButton))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 318, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    private void aboutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_aboutButtonActionPerformed
        // TODO add your handling code here:
        // display about information.
        JOptionPane.showMessageDialog(null, "Author: " + author + " Project Date: " + projectDate);
    }//GEN-LAST:event_aboutButtonActionPerformed

    private void currentSemesterComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_currentSemesterComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_currentSemesterComboBoxActionPerformed

    private void addSemesterSubmitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addSemesterSubmitButtonActionPerformed
        String semester = addSemesterTextfield.getText();
        SemesterQueries.addSemester(semester);
        addSemesterStatusLabel.setText("Semester " + semester + " has been added.");
        rebuildSemesterComboBoxes();
    }//GEN-LAST:event_addSemesterSubmitButtonActionPerformed

    private void addSemesterTextfieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addSemesterTextfieldActionPerformed
        // TODO add your handling code here:
        String semesterStringData =addSemesterTextfield.getText();
        System.out.println(semesterStringData);//KNRemove
    }//GEN-LAST:event_addSemesterTextfieldActionPerformed

    
    private void checkData() {
        try {
            FileReader reader = new FileReader("xzq789yy.txt");
            BufferedReader breader = new BufferedReader(reader);

            String encodedAuthor = breader.readLine();
            String encodedProject = breader.readLine();
            byte[] decodedAuthor = Base64.getDecoder().decode(encodedAuthor);
            author = new String(decodedAuthor);
            byte[] decodedProject = Base64.getDecoder().decode(encodedProject);
            projectDate = new String(decodedProject);
            reader.close();

        } catch (FileNotFoundException e) {
            //get user info and create file
            author = JOptionPane.showInputDialog("Enter your first and last name.");
            projectDate = new java.sql.Timestamp(Calendar.getInstance().getTime().getTime()).toString();

            //write data to the data file.
            try {
                FileWriter writer = new FileWriter("xzq789yy.txt", true);
                BufferedWriter bufferedWriter = new BufferedWriter(writer);

                // encode the output data.
                String encodedAuthor = Base64.getEncoder().encodeToString(author.getBytes());

                bufferedWriter.write(encodedAuthor);
                bufferedWriter.newLine();

                String encodedProject = Base64.getEncoder().encodeToString(projectDate.getBytes());
                bufferedWriter.write(encodedProject);

                bufferedWriter.close();
            } catch (IOException ioe) {
                ioe.printStackTrace();
                System.exit(1);
            }

        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }

    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(MainFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MainFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton aboutButton;
    private javax.swing.JLabel addSemesterStatusLabel;
    private javax.swing.JButton addSemesterSubmitButton;
    private javax.swing.JTextField addSemesterTextfield;
    private javax.swing.JButton changeSemesterButton;
    private javax.swing.JComboBox<String> currentSemesterComboBox;
    private javax.swing.JLabel currentSemesterLabel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTabbedPane jTabbedPane2;
    // End of variables declaration//GEN-END:variables
}

