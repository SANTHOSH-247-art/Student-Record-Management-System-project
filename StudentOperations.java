public interface StudentOperations {
    void addStudent(Student student);
    void displayAllStudents();
    Student searchStudent(int id) throws StudentNotFoundException;
    void updateStudent(int id, String name, int age, String department, double marks) throws StudentNotFoundException;
    void deleteStudent(int id) throws StudentNotFoundException;
    double calculateAverageMarks();
    void sortStudentsByMarks();
    void saveToFile();
    void loadFromFile();
}
