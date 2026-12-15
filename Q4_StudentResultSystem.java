class Person {
    protected String name;
    protected int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    protected int rollNumber;
    protected String department;

    Student(String name, int age, int rollNumber, String department) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.department = department;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Department: " + department);
    }
}

class GraduateStudent extends Student {
    private double cgpa;
    private String thesisTitle;

    GraduateStudent(String name, int age, int rollNumber, String department,
                    double cgpa, String thesisTitle) {
        super(name, age, rollNumber, department);
        this.cgpa = cgpa;
        this.thesisTitle = thesisTitle;
    }

    String getResult() {
        if (cgpa >= 8.5) return "Distinction";
        if (cgpa >= 7.0) return "First Class";
        return "Pass";
    }

    @Override
    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis Title: " + thesisTitle);
        System.out.println("Result: " + getResult());
        System.out.println("-------------------------");
    }
}

public class Q4_StudentResultSystem {
    public static void main(String[] args) {
        GraduateStudent s1 = new GraduateStudent(
            "Kavin", 23, 501, "Computer Science", 9.1, "Artificial Intelligence");
        GraduateStudent s2 = new GraduateStudent(
            "Divya", 24, 502, "Information Technology", 7.6, "Cloud Computing");
        GraduateStudent s3 = new GraduateStudent(
            "Ravi", 23, 503, "Electronics", 6.4, "Embedded Systems");

        s1.display();
        s2.display();
        s3.display();
    }
}
