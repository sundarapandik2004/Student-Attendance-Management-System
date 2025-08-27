import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

class Student {
    private String studentId;
    private String name;
    
    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }
    
    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    
    @Override
    public String toString() {
        return studentId + ": " + name;
    }
}

class Course {
    private String courseId;
    private String courseName;
    
    public Course(String courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }
    
    public String getCourseId() { return courseId; }
    public String getCourseName() { return courseName; }
    
    @Override
    public String toString() {
        return courseId + ": " + courseName;
    }
}

class AttendanceRecord {
    private String studentId;
    private String courseId;
    private Date date;
    private boolean present;
    
    public AttendanceRecord(String studentId, String courseId, Date date, boolean present) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.date = date;
        this.present = present;
    }
    
    public String getStudentId() { return studentId; }
    public String getCourseId() { return courseId; }
    public Date getDate() { return date; }
    public boolean isPresent() { return present; }
    
    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return studentId + " | " + courseId + " | " + sdf.format(date) + " | " + (present ? "Present" : "Absent");
    }
}

public class AttendanceManagementSystem {
    private List<Student> students;
    private List<Course> courses;
    private List<AttendanceRecord> attendanceRecords;
    private Scanner scanner;
    
    public AttendanceManagementSystem() {
        students = new ArrayList<>();
        courses = new ArrayList<>();
        attendanceRecords = new ArrayList<>();
        scanner = new Scanner(System.in);
    }
    
    public static void main(String[] args) {
        AttendanceManagementSystem system = new AttendanceManagementSystem();
        system.loadData(); 
        
        System.out.println("Welcome to Student Attendance Management System");
        
        boolean running = true;
        while (running) {
            system.displayMenu();
            int choice = system.getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    system.addStudent();
                    break;
                case 2:
                    system.addCourse();
                    break;
                case 3:
                    system.markAttendance();
                    break;
                case 4:
                    system.viewStudents();
                    break;
                case 5:
                    system.viewCourses();
                    break;
                case 6:
                    system.viewAttendance();
                    break;
                case 7:
                    system.generateReport();
                    break;
                case 8:
                    system.saveData();
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        System.out.println("Thank you for using the system!");
    }
    
    private void displayMenu() {
        System.out.println("\n===== Attendance Management System =====");
        System.out.println("1. Add Student");
        System.out.println("2. Add Course");
        System.out.println("3. Mark Attendance");
        System.out.println("4. View Students");
        System.out.println("5. View Courses");
        System.out.println("6. View Attendance Records");
        System.out.println("7. Generate Report");
        System.out.println("8. Exit");
        System.out.println("========================================");
    }
    
    private int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.next();
            System.out.print(prompt);
        }
        int input = scanner.nextInt();
        scanner.nextLine(); 
        return input;
    }
    
    private void addStudent() {
        System.out.println("\n--- Add New Student ---");
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        
        students.add(new Student(id, name));
        System.out.println("Student added successfully!");
    }
    
    private void addCourse() {
        System.out.println("\n--- Add New Course ---");
        System.out.print("Enter Course ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Course Name: ");
        String name = scanner.nextLine();
        
        courses.add(new Course(id, name));
        System.out.println("Course added successfully!");
    }
    
    private void markAttendance() {
        if (students.isEmpty() || courses.isEmpty()) {
            System.out.println("Please add students and courses first.");
            return;
        }
        
        System.out.println("\n--- Mark Attendance ---");
        
        
        System.out.println("Select a course:");
        for (int i = 0; i < courses.size(); i++) {
            System.out.println((i + 1) + ". " + courses.get(i));
        }
        int courseIndex = getIntInput("Enter course number: ") - 1;
        
        if (courseIndex < 0 || courseIndex >= courses.size()) {
            System.out.println("Invalid course selection.");
            return;
        }
        
        Course selectedCourse = courses.get(courseIndex);
        Date currentDate = new Date();
        
      
        for (Student student : students) {
            System.out.print("Is " + student.getName() + " present? (Y/N): ");
            String response = scanner.nextLine();
            boolean present = response.equalsIgnoreCase("Y");
            
            attendanceRecords.add(new AttendanceRecord(
                student.getStudentId(), 
                selectedCourse.getCourseId(), 
                currentDate, 
                present
            ));
        }
        
        System.out.println("Attendance marked successfully for " + selectedCourse.getCourseName());
    }
    
    private void viewStudents() {
        System.out.println("\n--- Student List ---");
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        
        for (Student student : students) {
            System.out.println(student);
        }
    }
    
    private void viewCourses() {
        System.out.println("\n--- Course List ---");
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        
        for (Course course : courses) {
            System.out.println(course);
        }
    }
    
    private void viewAttendance() {
        System.out.println("\n--- Attendance Records ---");
        if (attendanceRecords.isEmpty()) {
            System.out.println("No attendance records found.");
            return;
        }
        
        for (AttendanceRecord record : attendanceRecords) {
            System.out.println(record);
        }
    }
    
    private void generateReport() {
        System.out.println("\n--- Attendance Report ---");
        
        if (attendanceRecords.isEmpty()) {
            System.out.println("No attendance data available.");
            return;
        }
 
        Map<String, Map<String, List<AttendanceRecord>>> recordsByCourseAndStudent = new HashMap<>();
        
        for (AttendanceRecord record : attendanceRecords) {
            recordsByCourseAndStudent
                .computeIfAbsent(record.getCourseId(), k -> new HashMap<>())
                .computeIfAbsent(record.getStudentId(), k -> new ArrayList<>())
                .add(record);
        }
        
 
        for (String courseId : recordsByCourseAndStudent.keySet()) {
            System.out.println("\nCourse: " + getCourseName(courseId));
            
            Map<String, List<AttendanceRecord>> studentRecords = recordsByCourseAndStudent.get(courseId);
            for (String studentId : studentRecords.keySet()) {
                List<AttendanceRecord> records = studentRecords.get(studentId);
                long presentCount = records.stream().filter(AttendanceRecord::isPresent).count();
                double attendancePercentage = (double) presentCount / records.size() * 100;
                
                System.out.printf("  %s: %.2f%% attendance (%d/%d)%n", 
                    getStudentName(studentId), attendancePercentage, presentCount, records.size());
            }
        }
    }
    
    private String getStudentName(String studentId) {
        return students.stream()
            .filter(s -> s.getStudentId().equals(studentId))
            .findFirst()
            .map(Student::getName)
            .orElse("Unknown Student");
    }
    
    private String getCourseName(String courseId) {
        return courses.stream()
            .filter(c -> c.getCourseId().equals(courseId))
            .findFirst()
            .map(Course::getCourseName)
            .orElse("Unknown Course");
    }
    
    private void saveData() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("students.txt"))) {
            for (Student student : students) {
                writer.println(student.getStudentId() + "," + student.getName());
            }
        } catch (IOException e) {
            System.out.println("Error saving student data: " + e.getMessage());
        }
        
        try (PrintWriter writer = new PrintWriter(new FileWriter("courses.txt"))) {
            for (Course course : courses) {
                writer.println(course.getCourseId() + "," + course.getCourseName());
            }
        } catch (IOException e) {
            System.out.println("Error saving course data: " + e.getMessage());
        }
        
        try (PrintWriter writer = new PrintWriter(new FileWriter("attendance.txt"))) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            for (AttendanceRecord record : attendanceRecords) {
                writer.println(record.getStudentId() + "," + 
                    record.getCourseId() + "," + 
                    sdf.format(record.getDate()) + "," + 
                    record.isPresent());
            }
        } catch (IOException e) {
            System.out.println("Error saving attendance data: " + e.getMessage());
        }
        
        System.out.println("Data saved successfully.");
    }
    
    private void loadData() {
        
        try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    students.add(new Student(parts[0], parts[1]));
                }
            }
        } catch (IOException e) {
            System.out.println("No existing student data found or error loading: " + e.getMessage());
        }
        
        
        try (BufferedReader reader = new BufferedReader(new FileReader("courses.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    courses.add(new Course(parts[0], parts[1]));
                }
            }
        } catch (IOException e) {
            System.out.println("No existing course data found or error loading: " + e.getMessage());
        }
        
      
        try (BufferedReader reader = new BufferedReader(new FileReader("attendance.txt"))) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    try {
                        Date date = sdf.parse(parts[2]);
                        boolean present = Boolean.parseBoolean(parts[3]);
                        attendanceRecords.add(new AttendanceRecord(parts[0], parts[1], date, present));
                    } catch (Exception e) {
                        System.out.println("Error parsing attendance record: " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("No existing attendance data found or error loading: " + e.getMessage());
        }
    }
}