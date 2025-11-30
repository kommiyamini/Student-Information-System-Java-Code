// Student class with data encapsulation
class Student {
    private String name;
    private int age;
    private String grade;

    // Constructor
    public Student(String name, int age, String grade) {
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    // Getters (to access private data)
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGrade() {
        return grade;
    }

    // Method to display student information
    public void displayInfo() {
        System.out.println("----- Student Information -----");
        System.out.println("Name  : " + name);
        System.out.println("Age   : " + age);
        System.out.println("Grade : " + grade);
        System.out.println("--------------------------------");
    }
}

// Main class
public class StudentInfoSystem {
    public static void main(String[] args) {
        // Creating student objects
        Student s1 = new Student("Yamini", 20, "A");
        Student s2 = new Student("Rahul", 22, "B");

        // Displaying formatted student details
        s1.displayInfo();
        s2.displayInfo();
    }
}
