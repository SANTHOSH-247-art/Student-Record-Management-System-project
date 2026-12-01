public class Student extends Person {
    private int id;
    private String department;
    private double marks;

    public Student(int id, String name, int age, String department, double marks) {
        super(name, age);
        this.id = id;
        this.department = department;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public void displayDetails() {
        System.out.println("ID: " + id
                + " | Name: " + getName()
                + " | Age: " + getAge()
                + " | Department: " + department
                + " | Marks: " + marks);
    }

    public void displayDetails(String header) {
        System.out.println(header);
        displayDetails();
    }

    @Override
    public String toString() {
        return id + "," + getName() + "," + getAge() + "," + department + "," + marks;
    }
}
