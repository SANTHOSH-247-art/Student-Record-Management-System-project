import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public class StudentManager implements StudentOperations {
    private ArrayList<Student> students;
    private HashMap<Integer, Student> studentMap;
    private final String fileName;

    public StudentManager() {
        this.students = new ArrayList<>();
        this.studentMap = new HashMap<>();
        this.fileName = "students.txt";
        loadFromFile();
    }

    @Override
    public void addStudent(Student student) {
        if (studentMap.containsKey(student.getId())) {
            throw new IllegalArgumentException("Student with ID " + student.getId() + " already exists.");
        }
        students.add(student);
        studentMap.put(student.getId(), student);
        saveToFile();
    }

    public void addStudent(int id, String name, int age, String department, double marks) {
        Student student = new Student(id, name, age, department, marks);
        addStudent(student);
    }

    @Override
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\n--- Student Records ---");
        for (Student student : students) {
            student.displayDetails();
        }
    }

    @Override
    public Student searchStudent(int id) throws StudentNotFoundException {
        Student student = studentMap.get(id);
        if (student == null) {
            throw new StudentNotFoundException("Student with ID " + id + " not found.");
        }
        return student;
    }

    @Override
    public void updateStudent(int id, String name, int age, String department, double marks) throws StudentNotFoundException {
        Student student = searchStudent(id);
        student.setName(name);
        student.setAge(age);
        student.setDepartment(department);
        student.setMarks(marks);
        saveToFile();
    }

    @Override
    public void deleteStudent(int id) throws StudentNotFoundException {
        Student student = searchStudent(id);
        students.remove(student);
        studentMap.remove(id);
        saveToFile();
    }

    @Override
    public double calculateAverageMarks() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (Student student : students) {
            total += student.getMarks();
        }
        return total / students.size();
    }

    @Override
    public void sortStudentsByMarks() {
        if (students.isEmpty()) {
            System.out.println("No student records to sort.");
            return;
        }
        Collections.sort(students, new Comparator<Student>() {
            @Override
            public int compare(Student s1, Student s2) {
                return Double.compare(s2.getMarks(), s1.getMarks());
            }
        });
        saveToFile();
        System.out.println("Students sorted by marks (highest to lowest).");
        displayAllStudents();
    }

    @Override
    public void saveToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Student student : students) {
                writer.write(student.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving records to file: " + e.getMessage());
        }
    }

    @Override
    public void loadFromFile() {
        File file = new File(fileName);
        if (!file.exists()) {
            return;
        }
        students.clear();
        studentMap.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                if (parts.length != 5) {
                    continue;
                }
                try {
                    int id = Integer.parseInt(parts[0].trim());
                    String name = parts[1].trim();
                    int age = Integer.parseInt(parts[2].trim());
                    String department = parts[3].trim();
                    double marks = Double.parseDouble(parts[4].trim());
                    if (!studentMap.containsKey(id)) {
                        Student student = new Student(id, name, age, department, marks);
                        students.add(student);
                        studentMap.put(id, student);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid record in file: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading records from file: " + e.getMessage());
        }
    }

    public boolean hasStudents() {
        return !students.isEmpty();
    }
}
